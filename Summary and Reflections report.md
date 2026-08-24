Summary and Reflections 

Summary 

For Project One, I used JUnit testing to check the contact, task, and appointment services against the provided requirements. I tested both valid and invalid information along with boundary values. For example, the task tests included an ID exactly 10 characters long, a name exactly 20 characters long, and a description exactly 50 characters long. I also tested values over those limits and used assertThrows to make sure an IllegalArgumentException was produced. 

The tests were aligned with the requirements for each service. Contact tests covered the ID, names, phone number, address, adding, deleting, and updating. Task tests covered the ID, name, description, duplicate IDs, updates, deletion, and making sure the task ID couldn't be changed. Appointment tests covered the ID, description, null dates, past dates, duplicate IDs, and adding or deleting appointments. Testing both the limits and values outside of them helped verify that the code followed the requirements instead of only checking basic functions. 

I believe the JUnit tests were effective because all tests passed without failures or errors and the coverage was strong. The task and appointment production classes reached 100% coverage for both their main and service classes. ContactService.java also reached 100%, while Contact.java reached 86.5%. The difference in coverage also showed me that a lower percentage is worth reviewing, even when the tests themselves are passing. Even though Contact wasn't at 100%, its main requirements were still tested. I also don't think coverage alone proves software is free of defects, since the tests still have to check the correct requirements and expected results. 

When writing the tests, I tried to give each one a clear purpose. I used assertEquals for expected valid results and assertThrows for invalid input. For example, testContactIdTooLong() checks that an 11-character ID is rejected, while testContactIdExactlyTenCharacters() checks the valid limit. In AppointmentTest, I used System.currentTimeMillis() + oneDay for a future date and subtracted one day to test a past date. I also used testTaskIdNotUpdated() to make sure the task ID stayed unchanged. 

I kept the tests efficient by avoiding unnecessary steps. Tests such as testTaskIdTooLong() use assertThrows directly around object creation, and the appointment tests reuse the oneDay variable instead of using more complicated date calculations. The service tests also created only the objects needed for each situation. 

Testing Techniques 

The main technique I used was unit testing with JUnit, along with positive, negative, boundary value, and exception testing. I checked valid and invalid values, exact limits, null values, duplicate IDs, and dates. Boundary testing was especially useful because many of the requirements used exact character limits. Testing both the maximum allowed value and a value just over the limit helped confirm that the validation was working the way it was supposed to. Exception testing also helped verify that invalid input was rejected instead of being accepted or causing unexpected behavior. 

I didn't use integration, system, performance, load, or security testing because this project focused on individual classes and services. Integration and system testing would be more useful for a larger application with connected services or databases. Performance and load testing would matter for software with many users or large amounts of data, while security testing would be important for applications that store personal or financial information. Each technique has a different purpose, so the type of testing used would depend on the size of the project and what kind of problems could have the biggest impact. 

 

Testing Mindset 

While working on this project, I tried not to assume the code was correct just because the basic functions worked. I tested invalid values, null values, boundary values, duplicate IDs, and records that didn't exist. For example, I tested a valid appointment along with a past date, null date, and description that was too long. This helped me look at the code more like a tester instead of only as the person who wrote it. 

I also had to consider how the classes and services worked together. A class could validate its fields correctly, but the service still had to handle duplicate IDs, deletion, and updates correctly. The task ID requirement was a good example because the name and description could change while the ID had to stay the same. This made me pay more attention to how a change in one part of the service could affect another requirement. 

Testing my own code could also create bias because I already knew how I expected it to work. I tried to limit that by using the written requirements as the guide for my tests and deliberately testing values that should fail. This kept the tests focused on what the software was supposed to do instead of what I assumed my code did. Having requirements written down gave me something objective to compare the results against. 

Quality and Technical Debt 

Being disciplined about quality is important because small shortcuts can create bigger problems later. It would have been easy to stop after the valid cases worked, but that would have left null values, duplicate IDs, and values over the limits unchecked. Testing those situations gave me more confidence that the services worked outside of ideal conditions. It also showed me that quality isn't just about getting the program to run. The code has to keep working when users enter unexpected information or when the program reaches one of its limits. Spending a little more time on those cases during development can prevent much more work later. 

In future projects, I would try to avoid technical debt by keeping tests and requirements updated as the code changes. I would also fix warnings and known problems instead of leaving them for later. If a shortcut is needed because of a deadline, I would document it and return to it as soon as possible. Staying consistent with testing should make future changes easier and reduce the chance of older problems causing new ones.
