


#include <iostream>
#include <thread>
#include <chrono>
#include <iomanip>
#include <cstdlib>
using namespace std;

int main()
{
    // Set console color
    system("color 0B");
    system("title Percentage Calculator");

    // Welcome Screen
    cout << "\n\n";
    cout << "========================================\n";
    cout << "                                        \n";
    cout << "             WELCOME TO                \n";
    cout << "                                        \n";
    cout << "        PERCENTAGE CALCULATOR           \n";
    cout << "                                        \n";
    cout << "========================================\n";
    cout << "\n";
    cout << "        LOADING APPLICATION...\n";
    cout << "\n        Please wait...\n";

    // Wait for 1 second
    this_thread::sleep_for(chrono::seconds(1));

    // Clear Welcome Screen
    system("cls");

    // Main Screen
    cout << "========================================\n";
    cout << "          PERCENTAGE CALCULATOR         \n";
    cout << "========================================\n\n";

    cout << "  Welcome to your smart calculator!\n\n";
    cout << "  Version: 1.0\n";
    cout << "  Application: Percentage Calculator\n\n";

    cout << "----------------------------------------\n";

    float marks, maximummarks, percentage;

    cout << "\nEnter your obtained marks: ";
    cin >> marks;

    cout << "Enter maximum marks: ";
    cin >> maximummarks;

    if (maximummarks <= 0 || marks < 0)
    {
        cout << "\nInvalid marks entered!";
    }
    else
    {
        percentage = (marks / maximummarks) * 100;

        cout << fixed << setprecision(2);
        cout << "\nYour Percentage is: "
             << percentage << "%";
    }

    cout << "\n\nPress Enter to close...";
    cin.ignore();
    cin.get();

    return 0;
}
