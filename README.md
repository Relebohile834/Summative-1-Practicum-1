# Summative-1-Practicum-1
ST10508029 Relebohile Thato Phalatsi

I have designed and created an Android App using Kotlin in Android Studio. The application makes use of arrays, loops, and screen navigation. Users can add, view, and organise grocery items. The name of this application is Campsite Commander, it stores camping gear an food supplies as data, it allows users to categorize them (e.g., Shelter, Cooking, First Aid), and it provides a detailed checklist view. The app uses the users input data, prallel arrays, screen navigation and loops to manage the packing list. The following is a how-to-guide for this application:

This is the Splash Screen:
<img width="1919" height="1031" alt="Screenshot 2026-06-10 134604" src="https://github.com/user-attachments/assets/7ef5e675-5a35-418d-83f4-fcd7884924ba" />
It displays the "Campsite Commander" logo and title while the app loads. The code in the SplashActivity.kt allows the splash screen to transition to the Main Screen after 3 seconds (3000ms).
I also added a orange backrground to represent a nature-themed colour palette, and to make the app more visually appealing.

This is the Main Screen:
<img width="1919" height="1031" alt="Screenshot 2026-06-10 134548" src="https://github.com/user-attachments/assets/096cfe7f-befd-49a2-b0b6-2c48c76e8ba8" />
It displays a button written Add Gear. This button will take the user to another activity that will allow them to actually enter their data (their gear).
A text view that displays the total items packed is also present.
I also added a yellow backrground with dark green text to represent a nature-themed colour palette, and to make the app more visually appealing.

This is the Add Item Screen:
<img width="1919" height="1031" alt="Screenshot 2026-06-10 134626" src="https://github.com/user-attachments/assets/d2436135-0778-41f0-b99a-15759422ca59" />
This screen allows users to their gear, gear quantity, and it allows them to categorise their gear into 5 categories namely, Shelter, Cooking, First Aid, Food Supplies and Other. It also allows them to add a note or comment about the specific gear they have entered.
A button is included allowing them save the gear they have entered and once they click the button they will be redirected to the Main Screen. Once they are back on the Main Screen, the Total Items Packed should change from 0 to whatever quantity they input. 
From here they have the option to add more gear or they can click on the button that will take them to the Detailed View Screen where they can view all their gear in a full list with the notes or comments they may have made for themselves. This button is named "Detailed Inventory View"

This is the Detail View Screen:
<img width="1919" height="1034" alt="Screenshot 2026-06-10 134643" src="https://github.com/user-attachments/assets/05f8336c-2105-4682-b128-6e1da815780c" />
This screen displays the fll list of gear with details including, Item, Category, Quantity, and specific Notes/Comments.
A button named "Back to Base" is present to return the user back to the Main Screen.

These are screenshots of the application running in the emulator:
This is the Main Screen:
<img width="1919" height="1035" alt="Screenshot 2026-06-10 142825" src="https://github.com/user-attachments/assets/a2eea552-c0b5-4862-ba69-a89fe753fc4b" />

This is before I entered data:
<img width="1919" height="1030" alt="Screenshot 2026-06-10 142849" src="https://github.com/user-attachments/assets/9607f37e-771a-46dd-bd22-4ca3e5ca97ce" />

This is after I enterd data:
<img width="1919" height="1032" alt="Screenshot 2026-06-10 143005" src="https://github.com/user-attachments/assets/63d34611-8a33-40a1-aa30-9c19cbbbabbb" />

This is once I was redirected back to the Main Screen and the Total Items Packed changed from 0 to 1:
<img width="1919" height="1027" alt="Screenshot 2026-06-10 143022" src="https://github.com/user-attachments/assets/c786e066-d5f7-4626-b6a8-a37fff4d7a98" />

This is the Detailed View Screen:
<img width="1919" height="1030" alt="Screenshot 2026-06-10 143044" src="https://github.com/user-attachments/assets/1e2cdc80-a056-4bd8-8c7f-d2b52425733e" />

These are screenshots of the .kt files which can also be found with the .xml files in this repository:
<img width="1919" height="1036" alt="Screenshot 2026-06-10 144017" src="https://github.com/user-attachments/assets/3e73d72b-ef18-4063-9d10-258604303a48" />
<img width="1918" height="1032" alt="Screenshot 2026-06-10 144030" src="https://github.com/user-attachments/assets/ae402946-0ea8-4933-b19f-cd0ec5eddc07" />
<img width="1919" height="1037" alt="Screenshot 2026-06-10 144038" src="https://github.com/user-attachments/assets/ac384981-54af-4a38-ace5-47eba1a773f3" />
<img width="1919" height="1028" alt="Screenshot 2026-06-10 144046" src="https://github.com/user-attachments/assets/099a8619-8fbc-4911-b265-d938eea6f86a" />
<img width="1919" height="1029" alt="Screenshot 2026-06-10 144056" src="https://github.com/user-attachments/assets/ae69290d-fe5f-4fb3-b141-df6ef8c05321" />
<img width="1919" height="1030" alt="Screenshot 2026-06-10 144107" src="https://github.com/user-attachments/assets/776d704e-fd3a-4e4c-8e96-504dcfacb9b2" />
<img width="1919" height="1033" alt="Screenshot 2026-06-10 144115" src="https://github.com/user-attachments/assets/97592d77-5005-426d-9aaf-4264195a8097" />



