import java.util.Scanner;

public class edahab {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String pin = "9988";
        double shillingBalance = 500000;
        double dollarBalance = 250;

        System.out.println("==================================");
        System.out.println("         E-DAHAB SERVICE");
        System.out.println("==================================");

        System.out.println("Fadlan dooro lacagta");
        System.out.println("1. Shilling");
        System.out.println("2. Dollar");

        System.out.print("Dooro: ");
        int lacag = input.nextInt();

        if (lacag != 1 && lacag != 2) {
            System.out.println("Doorasho khaldan.");
            input.close();
            return;
        }

        System.out.println("\nFadlan dooro:");
        System.out.println("1. Xisaabtaada");
        System.out.println("2. Uwareeji");
        System.out.println("3. Kaarka Hadalka");
        System.out.println("4. Ku Iibso");
        System.out.println("5. Lacag La Baxid");
        System.out.println("6. Dahabshiil Account");

        System.out.print("Dooro: ");
        int menu = input.nextInt();

        switch (menu) {

            case 1:

                System.out.println("\n===== XISAABTAADA =====");
                System.out.println("1. Itus Haraagaaga");
                System.out.println("2. Warbixin Kooban");
                System.out.println("3. Badal PIN");
                System.out.println("4. Badal Luuqada");
                System.out.println("5. Liiska Magacyada");
                System.out.println("6. Daryeelka Macaamiisha");

                System.out.print("Dooro: ");
                int xisaab = input.nextInt();

                switch (xisaab) {

                    case 1:

                        System.out.print("Gali PIN kaaga: ");
                        String p1 = input.next();

                        if (p1.equals(pin)) {

                            if (lacag == 1) {
                                System.out.println("Haraagaagu waa: " + shillingBalance + " SOS");
                            } else {
                                System.out.println("Haraagaagu waa: $" + dollarBalance);
                            }

                            System.out.println("Taariikh: " + java.time.LocalDate.now());

                        } else {

                            System.out.println("PIN waa qaldan yahay.");

                        }

                        break;

                    case 2:

                        System.out.print("Gali PIN kaaga: ");
                        String p2 = input.next();

                        if (p2.equals(pin)) {

                            System.out.println("Dhaqdhaqaaqii ugu dambeeyey:");
                            System.out.println("Waxaad dirtay 100 SOS");
                            System.out.println("Taariikh: " + java.time.LocalDate.now());

                        } else {

                            System.out.println("PIN waa qaldan yahay.");

                        }

                        break;

                    case 3:

                        System.out.print("Gali PIN kii hore: ");
                        String oldPin = input.next();

                        if (oldPin.equals(pin)) {

                            System.out.print("Gali PIN cusub: ");
                            String newPin = input.next();

                            if (newPin.length() >= 4) {

                                pin = newPin;
                                System.out.println("Waad ku guuleysatay.");

                            } else {

                                System.out.println("PIN-ku waa inuu ka koobnaadaa ugu yaraan 4 lambar.");

                            }

                        } else {

                            System.out.println("PIN waa qaldan yahay.");

                        }

                        break;

                    case 4:

                        System.out.println("Dooro luuqada");
                        System.out.println("1. English");
                        System.out.println("2. Soomaali");

                        System.out.print("Dooro: ");
                        int lang = input.nextInt();

                        if (lang == 1) {

                            System.out.println("Your default language has been changed successfully to English.");

                        } else if (lang == 2) {

                            System.out.println("Luuqaddii waxaa loo beddelay Soomaali.");

                        } else {

                            System.out.println("Doorasho khaldan.");

                        }

                        break;

                    case 5:

                        System.out.println("1. Liiska Magacyada Gudaha");
                        System.out.println("2. Liiska Magacyada Dibadda");
                        System.out.println("Qaybtan waad sii ballaarin kartaa.");

                        break;

                    case 6:

                        System.out.println("Wac Daryeelka Macaamiisha: 152");

                        break;

                    default:

                        System.out.println("Doorasho khaldan.");

                }


                break;

            case 2:


                System.out.println("\n===== UWAREEJI =====");
                System.out.println("1. Uwareeji Mobile");
                System.out.println("2. Lacag Dirid Dibadda");

                System.out.print("Dooro: ");
                int transfer = input.nextInt();

                switch (transfer) {

                    case 1:

                        System.out.println("1. Lambarka Macaamiilka");
                        System.out.println("2. Liiska Magacyada");

                        System.out.print("Dooro: ");
                        int mobile = input.nextInt();

                        switch (mobile) {

                            case 1:

                                System.out.print("Gali lambarka macaamiilka: ");
                                String number = input.next();

                                System.out.print("Gali lacagta: ");
                                double amount = input.nextDouble();

                                System.out.print("Gali PIN kaaga: ");
                                String transferPin = input.next();

                                if (transferPin.equals(pin)) {

                                    if (lacag == 1) {

                                        if (amount <= shillingBalance) {

                                            shillingBalance -= amount;

                                            System.out.println("Lacagta waa la diray.");
                                            System.out.println("Lambarka: " + number);
                                            System.out.println("Haraaga: " + shillingBalance + " SOS");

                                        } else {

                                            System.out.println("Haraagaagu kuma filna.");

                                        }

                                    } else {

                                        if (amount <= dollarBalance) {

                                            dollarBalance -= amount;

                                            System.out.println("Lacagta waa la diray.");
                                            System.out.println("Lambarka: " + number);
                                            System.out.println("Haraaga: $" + dollarBalance);

                                        } else {

                                            System.out.println("Haraagaagu kuma filna.");

                                        }

                                    }

                                } else {

                                    System.out.println("PIN waa qaldan yahay.");

                                }

                                break;

                            case 2:

                                System.out.println("No Contact");
                                break;

                            default:

                                System.out.println("Doorasho khaldan.");
                        }

                        break;

                    case 2:

                        System.out.println("No Contact");
                        break;

                    default:

                        System.out.println("Doorasho khaldan.");
                }


                break;

            case 3:


                System.out.println("\n===== KAARKA HADALKA =====");
                System.out.println("1. Aniga");
                System.out.println("2. Qof Kale");

                System.out.print("Dooro: ");
                int card = input.nextInt();

                switch (card) {

                    case 1:

                        System.out.println("Dooro Operator");
                        System.out.println("1. RECHARGEOPT");

                        System.out.print("Dooro: ");
                        int operator = input.nextInt();

                        if (operator == 1) {

                            System.out.print("Gali lacagta: ");
                            double recharge = input.nextDouble();

                            System.out.print("Gali PIN kaaga: ");
                            String rechargePin = input.next();

                            if (rechargePin.equals(pin)) {

                                if (lacag == 1) {

                                    if (recharge <= shillingBalance) {

                                        shillingBalance -= recharge;

                                        System.out.println("Waad ku guuleysatay.");
                                        System.out.println("Waxaad ku shubatay " + recharge + " SOS");
                                        System.out.println("Haraaga: " + shillingBalance + " SOS");

                                    } else {

                                        System.out.println("Haraagaagu kuma filna.");

                                    }

                                } else {

                                    if (recharge <= dollarBalance) {

                                        dollarBalance -= recharge;

                                        System.out.println("Waad ku guuleysatay.");
                                        System.out.println("Waxaad ku shubatay $" + recharge);
                                        System.out.println("Haraaga: $" + dollarBalance);

                                    } else {

                                        System.out.println("Haraagaagu kuma filna.");

                                    }

                                }

                            } else {

                                System.out.println("PIN waa qaldan yahay.");

                            }

                        } else {

                            System.out.println("Doorasho khaldan.");

                        }

                        break;

                    case 2:

                        System.out.print("Gali lambarka qofka: ");
                        String number = input.next();

                        System.out.print("Gali lacagta: ");
                        double amount = input.nextDouble();

                        System.out.print("Gali PIN kaaga: ");
                        String qofPin = input.next();

                        if (qofPin.equals(pin)) {

                            System.out.println("Waad ku guuleysatay.");
                            System.out.println("Waxaad ugu shubtay " + number);
                            System.out.println("Lacagta: " + amount);

                        } else {

                            System.out.println("PIN waa qaldan yahay.");

                        }

                        break;

                    default:

                        System.out.println("Doorasho khaldan.");

                }


                break;


            case 4:

                System.out.println("\n===== KU IIBSO =====");

                System.out.print("Gali lambarka ganacsadaha: ");
                String merchant = input.next();

                System.out.print("Gali lacagta: ");
                double amount = input.nextDouble();

                System.out.print("Gali PIN kaaga: ");
                String buyPin = input.next();

                if (buyPin.equals(pin)) {

                    if (lacag == 1) {

                        if (amount <= shillingBalance) {

                            shillingBalance -= amount;

                            System.out.println("Waad ku guuleysatay.");
                            System.out.println("Waxaad ku iibsatay " + amount + " SOS");
                            System.out.println("Ganacsade: " + merchant);
                            System.out.println("Haraaga: " + shillingBalance + " SOS");

                        } else {

                            System.out.println("Haraagaagu kuma filna.");

                        }

                    } else {

                        if (amount <= dollarBalance) {

                            dollarBalance -= amount;

                            System.out.println("Waad ku guuleysatay.");
                            System.out.println("Waxaad ku iibsatay $" + amount);
                            System.out.println("Ganacsade: " + merchant);
                            System.out.println("Haraaga: $" + dollarBalance);

                        } else {

                            System.out.println("Haraagaagu kuma filna.");

                        }

                    }

                } else {

                    System.out.println("PIN waa qaldan yahay.");

                }


                break;


            case 5:

                System.out.println("\n===== LACAG LA BAXID =====");

                System.out.print("Gali lambarka Agent-ka: ");
                String agent = input.next();

                System.out.print("Gali lacagta: ");
                double cashOut = input.nextDouble();

                System.out.print("Gali PIN kaaga: ");
                String cashPin = input.next();

                if (cashPin.equals(pin)) {

                    if (lacag == 1) {

                        if (cashOut <= shillingBalance) {

                            shillingBalance -= cashOut;

                            System.out.println("Waad ku guuleysatay.");
                            System.out.println("Agent: " + agent);
                            System.out.println("Waxaad la baxday: " + cashOut + " SOS");
                            System.out.println("Haraaga: " + shillingBalance + " SOS");

                        } else {

                            System.out.println("Haraagaagu kuma filna.");

                        }

                    } else {

                        if (cashOut <= dollarBalance) {

                            dollarBalance -= cashOut;

                            System.out.println("Waad ku guuleysatay.");
                            System.out.println("Agent: " + agent);
                            System.out.println("Waxaad la baxday: $" + cashOut);
                            System.out.println("Haraaga: $" + dollarBalance);

                        } else {

                            System.out.println("Haraagaagu kuma filna.");

                        }

                    }

                } else {

                    System.out.println("PIN waa qaldan yahay.");

                }


                break;


            case 6:

                System.out.println("\n===== DAHABSHIIL ACCOUNT =====");
                System.out.println("1. Itus Haraagaaga");
                System.out.println("2. Lacag Dhigasho");
                System.out.println("3. Lacag Kala Bax Xisaabta Bankiga");
                System.out.println("4. Warbixin Kooban");

                System.out.print("Dooro: ");
                int bank = input.nextInt();

                switch (bank) {

                    case 1:

                        System.out.println("1. Aniga");
                        System.out.println("2. Qof Kale");

                        System.out.print("Dooro: ");
                        int account = input.nextInt();

                        if (account == 1) {

                            System.out.println("Majiro xisaab bangi oo la xiriira.");

                        } else if (account == 2) {

                            System.out.println("Majiro xisaab bangi oo la xiriira.");

                        } else {

                            System.out.println("Doorasho khaldan.");

                        }

                        break;

                    case 2:

                        System.out.println("Majiro wax diiwaan gelin ah.");
                        break;

                    case 3:

                        System.out.println("Majiro wax diiwaan gelin ah.");
                        break;

                    case 4:
                        break;

                    default:
                        System.out.println("Doorasho khaldan.");
                }

                input.close();
        }
    }}
//Abdirahmaan Ahmed Hassan  ID=C6240123
