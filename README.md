# Smart CV Analyser

A Java application that automatically analyses and scores CVs against job descriptions using intelligent keyword matching and skills assessment.

## Features
- **CV Parsing**: Extracts information from text-based CV files
- **Keyword Matching**: Compares CV content against job requirements
- **Skills Assessment**: Evaluates candidate skills against job specifications
- **Scoring System**: Provides quantitative ranking of candidates
- **Recruiter Dashboard**: User-friendly interface for viewing candidate matches

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- File I/O handling
- Text parsing algorithms

## Project Structure
```
src/
 model/          # Data models (Candidate, Job, Skill)
 parser/         # CV parsing logic
 processor/      # Job matching algorithms
 recruiter/      # Dashboard interface
 util/           # File handling utilities
```

## How It Works
1. Reads job description from `data/job_description.txt`
2. Parses candidate CVs from the `extra/` folder
3. Matches candidate skills and experience against job requirements
4. Calculates compatibility scores
5. Displays ranked results in the recruiter dashboard

## Setup Instructions
1. Clone the repository
2. Open in IntelliJ IDEA or any Java IDE
3. Add your job description to `data/job_description.txt`
4. Place candidate CVs in the `extra/` folder
5. Run `Main.java`

## Sample Data
The project includes sample CVs in the `extra/` folder for testing purposes.

## Academic Project
Developed as part of Software Principles Module at Anglia Ruskin University (Year 1)
