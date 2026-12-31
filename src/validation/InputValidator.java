package validation;

import exception.ValidationException;

public class InputValidator {

    //=========================
    // NAME
    //=========================

    public static void validateName(String name)
            throws ValidationException {

        if(name==null || name.trim().length()==0){

            throw new ValidationException(
                    "Name cannot be empty."
            );

        }

        for(int i=0;i<name.length();i++){

            char ch=name.charAt(i);

            if(!((ch>='A' && ch<='Z') ||

                    (ch>='a' && ch<='z') ||

                    ch==' ')){

                throw new ValidationException(

                        "Name should contain only alphabets."

                );

            }

        }

    }

    //=========================
    // MOBILE
    //=========================

    public static void validateMobile(String mobile)
            throws ValidationException{

        if(mobile.length()!=10){

            throw new ValidationException(

                    "Mobile Number must contain exactly 10 digits."

            );

        }

        for(int i=0;i<mobile.length();i++){

            char ch=mobile.charAt(i);

            if(ch<'0' || ch>'9'){

                throw new ValidationException(

                        "Mobile Number should contain digits only."

                );

            }

        }

    }

    //=========================
    // EMAIL
    //=========================

    public static void validateEmail(String email)
            throws ValidationException{

        int at=email.indexOf('@');

        int dot=email.lastIndexOf('.');

        if(at<=0 || dot<=at+1 || dot==email.length()-1){

            throw new ValidationException(

                    "Invalid Email Address."

            );

        }

    }

    //=========================
    // LICENSE
    //=========================

    public static void validateLicense(String license)
            throws ValidationException{

        if(license.length()<15 || license.length()>16){

            throw new ValidationException(

                    "Invalid Driving License."

            );

        }

        for(int i=0;i<2;i++){

            char ch=Character.toUpperCase(

                    license.charAt(i)

            );

            if(ch<'A' || ch>'Z'){

                throw new ValidationException(

                        "License should start with state code."

                );

            }

        }

        for(int i=2;i<license.length();i++){

            char ch=Character.toUpperCase(

                    license.charAt(i)

            );

            boolean letter=(ch>='A' && ch<='Z');

            boolean digit=(ch>='0' && ch<='9');

            if(!(letter || digit)){

                throw new ValidationException(

                        "License contains invalid characters."

                );

            }

        }

    }

    //=========================
    // PASSWORD
    //=========================

    public static void validatePassword(String password)
            throws ValidationException{

        if(password.length()<6){

            throw new ValidationException(

                    "Password must contain minimum 6 characters."

            );

        }

    }

    //=========================
    // PASSENGERS
    //=========================

    public static void validatePassengers(int passengers)
            throws ValidationException{

        if(passengers<1 || passengers>7){

            throw new ValidationException(

                    "Passenger count must be between 1 and 7."

            );

        }

    }

    //=========================
    // LUGGAGE
    //=========================

    public static void validateLuggage(int luggage)
            throws ValidationException{

        if(luggage<0){

            throw new ValidationException(

                    "Luggage cannot be negative."

            );

        }

        if(luggage>6){

            throw new ValidationException(

                    "Maximum luggage allowed is 6."

            );

        }

    }

    //=========================
// GENDER
//=========================

    public static void validateGender(String gender)
            throws ValidationException {

        if (gender == null || gender.trim().length() == 0) {

            throw new ValidationException(
                    "Gender cannot be empty."
            );

        }

        for (int i = 0; i < gender.length(); i++) {

            char ch = gender.charAt(i);

            if (!((ch >= 'A' && ch <= 'Z') ||
                    (ch >= 'a' && ch <= 'z') ||
                    ch == ' ')) {

                throw new ValidationException(
                        "Gender should contain only alphabets."
                );

            }

        }

        String g = gender.trim().toLowerCase();

        if (!(g.equals("male") ||
                g.equals("female") ||
                g.equals("other"))) {

            throw new ValidationException(
                    "Enter Male, Female or Other."
            );

        }

    }

}