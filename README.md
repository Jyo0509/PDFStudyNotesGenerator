# Personal Generative AI Portfolio

- **Name:** JYOTHISHA B
- **Course / Batch:** BE Electronics and Communication(ECE) / 2028-CP(2)-AJ-TI03
- **GitHub:** https://github.com/Jyo0509/PDFStudyNotesGenerator

## Skills practised
Java, Java Swing, Eclipse, Apache PDFBox 3.0.8, prompt writing, AI-assisted learning and troubleshooting, testing, and documenting limitations.

## Portfolio
- [1. Prompt templates](1-prompt-templates/README.md)
- [2. AI coding and debugging](2-ai-coding/README.md)
- [3. Productivity samples](3-productivity/README.md)
- [4. AI mini-project](4-ai-mini-project/README.md)
- [5. Reflection](5-reflection.md)

## Project: PDF Study Notes Generator
A Java Swing desktop application that lets a user select a PDF, extracts its text with Apache PDFBox, displays it as bullet-style lines, and saves it as a text file.

**Important accuracy note:** The current app uses PDF extraction and simple line formatting. It does not call an AI model or API. Its output is not AI-generated semantic summarisation. AI assistance was used during learning, planning and troubleshooting.

## Run
1. Open the project in Eclipse.
2. Add Apache PDFBox 3.0.8 to the build path.
3. Run `Main.java`.
4. Choose a valid PDF, generate notes, review them, and save the text file.

## Before final submission
Add real screenshots; test at least two more PDFs and record actual results; replace student placeholders; ask the trainer what to enter for Project Live URL because this is a desktop app, not a hosted website.


## AI PDF Study Notes Generator – Streamlit Deployment

### Project Description
A web-based application that uses Google Gemini AI to generate study notes from uploaded PDF documents.

### Technologies Used
- Python
- Streamlit
- Google Gemini API
- PyPDF

### How It Works
1. Upload a PDF document.
2. The application extracts text from the PDF.
3. Gemini AI analyzes the extracted text.
4. The application generates organized study notes.
5. Download the generated notes as a TXT file.

### Live Project
https://pdfstudynotesgenerator-lcchtmybgnod2mhwf845xr.streamlit.app

### Testing Results

| Test Input | Result |
|---|---|
| Java OOP PDF | Passed |
| Java Data Structures PDF | Passed |
| AI note generation | Passed |
| Download study notes | Passed |

### Responsible AI
- The application uses Gemini AI to generate notes from uploaded PDF text.
- Users should verify important information against the original PDF.
- API keys are stored securely using Streamlit Secrets.
- Avoid uploading confidential or sensitive documents.

### Known Limitation
The current version extracts up to 30,000 characters of PDF text for AI processing. Scanned PDFs without extractable text may not work.
