PDF Study Notes Generator

1. Problem Statement

Students often need to read and organize information from PDF study materials. This project helps extract text from PDF files and save it as simple study notes.

2. Project Objective

To develop a Java desktop application that can:

- Select a PDF file.
- Extract text from the PDF.
- Display the extracted text as bullet-style notes.
- Save the notes as a text file.

3. Technologies Used

- Java
- Java Swing
- Apache PDFBox 3.0.8
- Eclipse IDE

4. Working Process

1. Open the application.
2. Click Choose PDF.
3. Select a valid PDF file.
4. Click Generate Notes.
5. Review the extracted text.
6. Click Save Notes to save the output.

5. Implementation

The application uses Java Swing for the graphical interface and Apache PDFBox for PDF text extraction. PDFTextStripper extracts the text from the selected document.

6. Sample Input and Output

Input: Sample2.pdf

Output: A text file containing the extracted PDF text arranged as bullet-style lines.

Add actual screenshots of the application and output here before submission.

7. Testing

- A valid PDF was successfully processed during development.
- An earlier input produced an "End-of-File expected" error.
- A replacement PDF was created using Microsoft Word's Print to PDF option and processed successfully.
- Additional tests with different PDFs are still required.

8. Improvement

The original problematic PDF was replaced with a valid PDF. The application was tested again and successfully processed the replacement file.

9. Responsible AI

- Verify extracted notes against the original PDF.
- Do not upload confidential documents to external AI services without permission.
- AI-generated content, if added in a future version, should be checked for incorrect or missing information.

10. Current Limitation

The current application extracts and formats PDF text. It does not yet connect to an AI model or generate semantic summaries. AI integration is a future improvement.

11. Future Scope

- Add AI-based summarization.
- Generate flashcards.
- Support scanned PDFs using OCR.
- Improve formatting for tables and multiple columns.
