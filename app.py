import streamlit as st
from pypdf import PdfReader
from google import genai
from io import BytesIO

st.set_page_config(
    page_title="PDF Study Notes Generator",
    page_icon="📚"
)

st.title("📚 AI PDF Study Notes Generator")
st.write("Upload a PDF and let Gemini AI create study notes.")

# Read API key securely from Streamlit Secrets
try:
    api_key = st.secrets["GEMINI_API_KEY"]
    client = genai.Client(api_key=api_key)
except Exception:
    st.error("Gemini API key is not configured. Please add it in Streamlit Secrets.")
    st.stop()

uploaded_file = st.file_uploader(
    "Choose a PDF file",
    type=["pdf"]
)

if uploaded_file:
    if st.button("Generate AI Study Notes"):
        try:
            reader = PdfReader(BytesIO(uploaded_file.getvalue()))

            pdf_text = "\n".join(
                page.extract_text() or ""
                for page in reader.pages
            )

            if not pdf_text.strip():
                st.warning("No readable text found in this PDF.")
                st.stop()

            with st.spinner("Gemini AI is generating your study notes..."):
                response = client.models.generate_content(
                    model="gemini-3.5-flash-lite",
                    contents=(
                        "Create clear and useful study notes from this PDF. "
                        "Include important concepts, headings, key points, "
                        "and definitions. Do not invent information.\n\n"
                        + pdf_text[:30000]
                    )
                )

            notes = response.text

            st.success("AI study notes generated successfully!")
            st.subheader("Your AI-Generated Study Notes")
            st.markdown(notes)

            st.download_button(
                "Download Study Notes",
                data=notes,
                file_name="AI_Study_Notes.txt",
                mime="text/plain"
            )

        except Exception as error:
            st.error(f"Error generating notes: {error}")
