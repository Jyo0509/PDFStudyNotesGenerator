PDF Study Notes Generator

Problem Statement

Students need an easy way to extract and organize text from PDF study materials.

Objective

Create a Java desktop application that extracts PDF text, displays it as bullet-style notes, and saves the notes in a text file.

Technologies

- Java
- Java Swing
- Apache PDFBox 3.0.8
- Eclipse IDE

Workflow

1. Select a PDF file.
2. Extract text using PDFBox.
3. Display the extracted text in the application.
4. Save the notes as a text file.

Implementation

The application uses Java Swing for its interface and Apache PDFBox for extracting PDF text using PDFTextStripper.

Sample Input and Output

Input: "Sample2.pdf"

Output: A text file containing the extracted PDF text in bullet-style format.

Testing

- A valid PDF was successfully processed during development.
- An earlier input produced an "End-of-File expected" error.
- A replacement PDF created using Microsoft Word's Print to PDF option was processed successfully.
- Additional tests with different PDFs are pending.

Improvement

The problematic input was replaced with a valid PDF, and the application was tested again successfully.

Responsible AI

- Check extracted notes against the original PDF.
- Do not upload confidential documents to external AI services without permission.
- Check any future AI-generated summaries for missing or incorrect information.

Current Limitation

The application currently extracts and formats text. It does not yet connect to an AI model or perform AI summarization.

Future Scope

- AI-based summarization.
- Flashcard generation.
- OCR for scanned PDFs.
- Better formatting for tables and columns.


Test Results

The application was tested with three PDF files.

Test Input| Result
Sample2.pdf| Passed – PDF text extracted
Java Data Structures PDF (3 pages)| Passed – notes generated
Java OOP PDF (3 pages)| Passed – notes generated

Save Test: Generated notes were successfully saved as TXT files.

Screenshots:

- "java-oop-test.png"
- "java-data-structures-test.png"

Observed limitation: The current Java application extracts and formats PDF text into bullet-style notes. It does not yet connect to an AI model or generate AI summaries.

Future improvement: Integrate an AI summarization step and test the improved application again.
