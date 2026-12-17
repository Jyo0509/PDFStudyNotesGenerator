import streamlit as st
from pypdf import PdfReader
from io import BytesIO

st.set_page_config(
    page_title="PDF Study Notes Generator",
    page_icon="📚"
)

st.title("📚 PDF Study Notes Generator")
st.write("Upload a PDF and generate text-based study notes.")

uploaded_file = st.file_uploader(
    "Choose a PDF file",
    type=["pdf"]
)

if uploaded_file is not None:
    try:
        reader = PdfReader(BytesIO(uploaded_file.getvalue()))
        extracted_text = []

        for page_number, page in enumerate(reader.pages, start=1):
            text = page.extract_text() or ""
            if text.strip():
                extracted_text.append(
                    f"Page {page_number}\n{text.strip()}"
                )

        if extracted_text:
            notes = "\n\n".join(
                f"• {line.strip()}"
                for section in extracted_text
                for line in section.splitlines()
                if line.strip()
            )

            st.success("PDF processed successfully!")
            st.subheader("Generated Study Notes")
            st.text_area("Your notes", notes, height=350)

            st.download_button(
                "Download Notes",
                data=notes,
                file_name="study_notes.txt",
                mime="text/plain"
            )
        else:
            st.warning("No extractable text was found in this PDF.")

    except Exception as error:
        st.error(f"Could not process this PDF: {error}")
