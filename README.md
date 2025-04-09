# GitHub Profile Viewer

A simple desktop application made in JavaFX for viewing GitHub profile stats.

## Getting started

You need a [personal access token](https://docs.github.com/en/authentication/keeping-your-account-and-data-secure/managing-your-personal-access-tokens#creating-a-fine-grained-personal-access-token) from GitHub in order to access their REST API.

Using [config-example.properties](./src/main/resources/profileviewer/api/config-example.properties) as a template, create a `config.example` in the same folder, and add your API key.

You should now be ready to run the application! Run the `main` function in [App.java](./src/main/java/profileviewer/App.java)

## App description

This application is a simple JavaFX desktop app, made when I took the a course in [Object-Orientend Programming](https://www.ntnu.edu/studies/courses/TDT4100) at NTNU. It serves the purpose of giving users the ability to search for GitHub users and viewing their profile and statistics.

The app consists of three tabs. The first one, named "Profile Summary" is where the user can enter the name of someone on GitHub, and their profile data will be retrieved, and the info will be updated.
The second tab is "Repositories". Here, you can see a list of this user's repositories. You can see the name, number of stars, forks and what the programming language used is.
The third and last tab is "Latest Commits". Here, a list of this user's latest commits is shown.
This includes only their own public repositories. At most, the list will show the latest five repositories, and five commits in each of these.

## Class diagram of some of the classes in the project

<details>

<summary>See class diagram</summary>

![UML class diagram for GitHub Profile Viewer](./assets/GitHub%20Profile%20Viewer%20UML%20Class%20Diagram.png)

</details>

## Questions related to the course

1. What parts of the curriculum are used in the project, and in what way? (For example usage of inheritance, interfaces, delegation, etc.)

    This project shows usage of interfaces, delegation, interaction between classes, UML class diagrams and general object-oriented design.
    Two interfaces have been used, namely `IStorageManager` and `IAPIClient`. Both of these specify what such classes should include.
    In this way, the users of the classes can be sure of what opportunities they have when using the classes.

    Furthermore, delegation is widely used in the project. This is to enable splitting up code into multiple smaller parts which cooperate.
    An example of this is the `APIClient` dealing with API requests, and the `UserModel` delegates that task to it. The model itself focuses on processing and providing filtered, sorted and ready data to other classes.
    The `UserModel` class is primarily used by the main controller.

2. If not all parts of the curriculum are used in the project, how could you use those parts in the app?

    An example of an usued part of the curriculum is inheritance.
    This could be used if we had multiple models, or if we in some way needed to give functionality to multiple classes without duplicated code.
    Generally, if the project would get bigger over time, inheritance could become more of an interest, because larger structures can (sometimes) benefit more from inheritance.

3. How does the code compare to the Model-View-Controller principle?
(Note: It is not necessary that your code is perfect in terms of Model-View-Controller standards. It is possible (and good) to reflect on weaknesses in your code)

    The Model-View-Controller principle is about delegating the different tasks an app performs to multiple classes.
    The model, a class managing the state and data the application uses, is the `UserModel` in this project.
    Next, we have the view - in this project, FXML has been used, and it constitutes the view.
    The controller is the link between these two. It is responsible for updating the application user interface, handle clicks and similar events.
    The controller should generally use the model to retrieve the data needed, and show it using the view.
    This project has two controllers, namely `MenuController` for the first screen and `MainController` for the app itself.

    In general, the code seems to follow the MVC principle quite well. As always, there exist opportunities for refactoring and cleaning up the code.
    A significant part of the project was the refactoring from having too much business logic in the controller, and moving this to a seperate class (the model).
    I think this was an important step in following the MVC principle, and that it couldn't really have been done if this step wasn't performed.

4. How have you tested your app, and why have you chosen the tests you have? Have you tested all parts of the code?
If not, how have you prioritized which parts are tested and which are not? (The idea here is that you should reflect on your own use of tests)

    Currently, the project has tests covering three classes. Let's take a look at each of these one by one.

    The tests for the `StorageManager` check whether loading and saving `User` object works correctly.
    If the read and write succeeds, the tests succeed as well.
    The tests also prepare an environment to work in, namely by creating a directory and file to write to.

    Next, we have the tests for the `UserModel`. These are the tests that required by far the most research, effort and code.
    The reason for this is that the `UserModel` delegates HTTP requests to `APIClient` in the background.
    A unit test is supposed to test one part of the code, and only that. They should not be dependent on external services, like the GitHub API.
    To avoid issues with the tests if the API is down and to improve their performance significantly, Mockito has been used.
    This is a library which mocks (replaces) classes and data with "examples". In our case, this is used to avoid actually contacting the GitHub API.
    This is done by using saved JSON files with example responses instead of contacting the real API. This way, we get fast and predictable results.

    At last, we also test the `User` class itself.
    The tests check whether the constructor is working properly, and if data is saved correctly.
    An important part of the tests here, is whether the `getRawValues` method is implemented correctly.
    This is crucial, as this method is used when saving user data to the CSV file.
    If the method would be implemented wrong, or give unexpected values, we wouldn't be able to load the user data from the file later.

    There are still parts of the code that are left untested. Whenever the opportunity comes, these parts should also be included by tests to increase test coverage and make sure the app is running smoothly.
    In the future, the tests should also include testing of the JavaFX user interface. This will ensure the controller is working correctly, and that the user experience is as expected.
