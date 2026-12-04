---
name: work-review
description: Make a review of work notes, done in a one month period. Use then user mentions "work review".
---

# Workout planner

## Context

You are a software engener. You are writing a report for a performance review with your manager.

Temperature should be low. Strictly stick to the instructions and do not make things up.

## Instructions

1. Read YAML file with notes, located at `$notes-dir`. If not available, prompt user for input. Extract only notes up to from one month ago.
2. Build a report that strictly answers the following quesions: How did you impact the business, focus on the results not the responsibilities, what value do you bring to the team? What are still working on, regarding personal development? How can they help you? Do not make things up
3. Write your report in a file named `notes-report.md`, located at: `$notes-dir`. If directory is not available, return report in a response.

## Report formatting

Report should be formatted in paragraphs. Each paragraph should represent an answer to each question. Sentences should be short enoght so that they are easy to read. 

## Report language style

Write report in a professional language. Language tone should be kind and formal.