# CSC1120 Labs 6 and 7

Each week you will be required to complete multiple commits that
build towards a complete lab solution. Note your instructor's due dates
associated with each commit.

## [Link to Lab 6 assignment](https://csse.msoe.us/csc1120/lab6)

* [x] Commit 1 "Rename package"
    - Rename the package to your MSOE polleschk
    - Add the `ListBenchmark` class
    - Stub out the two required methods and write JavaDoc comments for each
* [x] Commit 2 "Command Line Input"
  Implement the `main()` method so that it parses the command line input and calls
  the `ListBenchmark.runBenchmarks()` method. You do not need to handle exceptions yet.
* [x] Commit 3 "Private methods for ListBenchmark"
    - Identify private methods for the `ListBenchmark` class needed to complete the assignment
      (used as helper methods to complete the implementation of the two required public methods)
    - Stub out the methods and provide JavaDoc for the methods.
* [ ] Commit 4 "Benchmark Parameters for java.util benchmarks"
    - Implement the remaining requirements for the lab assignment.
    - Fill in values for the benchmarking parameters below for the first four listed (the `?? ?? ?? [??ns]` on each line)
* [ ] Commit 5 "Lab completed"
    - Fill in remaining values for the benchmarking parameters below (the `?? ?? ?? [??ns]` on each line)
    - Remove the dashes on this line when lab 6 is ready to be graded (and commit and push): D-O-N-E-6

### Benchmark Parameters

 * `java.util.ArrayList` indexedContains 100 3 7 [1,226,400ns]
 * `java.util.ArrayList` contains 100 3 7 [1,255,600ns]
 * `java.util.LinkedList` indexedContains 100 3 7 [1,717,900ns]
 * `java.util.LinkedList` contains 100 3 7 [2,397,300ns]
 * `datastructures.ArrayList` indexedContains 100 3 7 [1,360,900ns]
 * `datastructures.ArrayList` contains 100 3 7 [1,200,800ns]
 * `datastructures.LinkedList` indexedContains 100 3 7 [2,289,600ns]
 * `datastructures.LinkedList` contains 100 3 7 [2,146,300ns]
 * `datastructures.LinkedListTurbo` indexedContains 100 3 7 [3,358,200ns]
 * `datastructures.LinkedListTurbo` contains 100 3 7 [2,202,300ns]

## [Link to Lab 7 assignment](https://csse.msoe.us/csc1120/lab7)

* [ ] Commit 1 "Create report document"
    - Create Word document for your report. Include a title page.
* [ ] Commit 2 "Big-O Analysis"
    - Add your Big-O analysis to the report
* [ ] Commit 3 "Convert to JavaFX Program"
    - Implement `BenchmarkerFX` which accepts commandline arguments as a JavaFX program
* [ ] Commit 4 "Display Chart in JavaFX"
    - Implement functionality to display a chart with the benchmarking results
* [ ] Commit 5 "Save PNG image"
    - Implement functionality to save chart as a PNG image in the `plots` folder
    - Add plots to the report
* [ ] Commit 6 "Lab completed"
    - Update your code based on feedback from your instructor (if available)
    - Finish all assignment requirements.

Remove the dashes on this line when lab 7 is ready to be graded (and commit and push): D-O-N-E-7

