package System;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Scanner;
import javax.swing.JOptionPane;
public class Data 
{
    String fname, lname, uname, password, phone, id, card, expiry, cvv, UserName, datee;  
    float money = 0, per;
    int loan, cert, times, month, months;
    public Data()
    {
        
    }

    public Data(String phone, String id, String card) 
    {
        this.phone = phone;
        this.id = id;
        this.card = card;
    }
    
    public Data(String fname, String lname, String uname, String password, String phone, String id, String card, String expiry, String cvv)
    {
        this.fname = fname;
        this.lname = lname;
        this.uname = uname;
        this.password = password;
        this.phone = phone;
        this.id = id;
        this.card = card;
        this.expiry = expiry;
        this.cvv = cvv;
    }
    public void WriteSignup() throws IOException
    {
        FileWriter fr = new FileWriter("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt",true);
        PrintWriter pr = new PrintWriter(fr, true);
        pr.println(fname+" " + lname + " " + uname + " " + password + " " + phone + " " + id + " " + card + " " + expiry + " " + cvv + " " + money + " ");
        pr.close();
        fr.close();
    }
    public boolean CheckSignup() throws Exception
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            
            if(UserName.equals(uname) || PhoneNumber.equals(phone) || IDNumber.equals(id) || CardNumber.equals(card) )
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckUserName() throws IOException
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(UserName.equals(uname))
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckPhoneNumber() throws IOException
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(PhoneNumber.equals(phone))
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckIDNumber() throws IOException
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(IDNumber.equals(id))
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckCardNumber() throws IOException
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(CardNumber.equals(card))
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckPassword() throws IOException
    {
        int x = 1;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(Password.equals(password))
            {
                x = 0;
                break;
            }
            else 
            {
                x = 1;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public boolean CheckForgetpassword() throws Exception
    {
        int x = 0;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV, newpassword = "-"; 
        float Money;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if (PhoneNumber.equals(phone) && IDNumber.equals(id) && CardNumber.equals(card) )
            {
                pr.println(FirstName+" " + LastName + " " + UserName + " " + newpassword + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                x = 1;
            }
            else 
            {
                pr.println(FirstName+" " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
        if (x == 0) {return false;}
        else {return true;}
    }
    public void ChangePassword(String newpassword) throws IOException
    {
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if (Password.equals("-"))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + newpassword + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
            else 
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
    }
    public boolean Login(String LogUsername, String LogPassword) throws Exception
    {
        int x = 0;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File account = new File ("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\account.txt");
        FileWriter fr = new FileWriter(account);
        PrintWriter pr = new PrintWriter(fr,true);
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(Password.equals(LogPassword) && UserName.equals(LogUsername) || PhoneNumber.equals(LogUsername))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                x = 1;
                break;
            }
            else
            {
                x = 0;
            }
        }
        scan.close();
        fr.close();
        pr.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public void CurrentAccount() throws Exception 
    {
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\account.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            fname = scan.next();
            lname = scan.next();
            uname = scan.next();
            password = scan.next();
            phone = scan.next();
            id = scan.next();
            card = scan.next();
            expiry = scan.next();
            cvv = scan.next();
            money = scan.nextFloat();
        }
        scan.close();
    }
    public void Deposit(float Newmoney) throws Exception
    {
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editd.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if (UserName.equals(uname))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (Newmoney + Money) + " ");
            }
            else 
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile); 
    }
    public void Withdraw(float Newmoney) throws Exception
    {
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if (UserName.equals(uname))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (Money - Newmoney) + " ");
            }
            else 
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile); 
    }
    public void Refresh() throws IOException
        {
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File account = new File ("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\account.txt");
        FileWriter fr = new FileWriter(account);
        PrintWriter pr = new PrintWriter(fr,true);
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if(UserName.equals(uname))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                break;
            }
        }
        scan.close();
        fr.close();
        pr.close();         
    }
    public boolean CheckTrans(String Username) throws FileNotFoundException
    {
        int x = 0;
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV; 
        float Money;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if( PhoneNumber.equals(Username) || UserName.equals(Username))
            {
                x = 1;
                break;
            }
            else 
            {
                x = 0;
            }
        }
        scan.close();
        if (x == 0) {return false;}
        else {return true;}
    }
    public void Transfer(String from, String to, float Newmoney) throws Exception
    {
        String FirstName, LastName, UserName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
        float Money;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            FirstName = scan.next();
            LastName = scan.next();
            UserName = scan.next();
            Password = scan.next();
            PhoneNumber = scan.next();
            IDNumber = scan.next();
            CardNumber = scan.next();
            ExpiryDate = scan.next();
            CVV = scan.next();
            Money = scan.nextFloat();
            if (UserName.equals(from))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (Money - Newmoney) + " ");
            }
            else if (UserName.equals(to))
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (Money + Newmoney) + " ");
            }
            else 
            {
                pr.println(FirstName + " " + LastName + " " + UserName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile); 
    }
    public boolean Checkcert(String user) throws Exception
    {   
        int x = 1;
        String UserName, datee; 
        int cert, times, month,months;
        float per;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months = scan.nextInt();
            if(UserName.equals(user))
            {
                x = 0;
                this.UserName = UserName;
                this.cert = cert;
                this.per = per;
                this.times = times;
                this.datee = datee;
                this.month = month;
                this.months = months;
                break;
            }
            else 
            {
                x = 1;  
            }
        }
        scan.close();
        if(x == 0){return false;}
        else{return true;}
    }
    public void writecert(String user, int cert,Float per, int times,int month) throws Exception
    {
        Date date = new Date();
        int d, m, y;
        d = date.getDate();
        m = date.getMonth()+1+month;
        y = date.getYear()+1900;
        if(m>12)
        {
            m = m - 12;
            y = y + 1;
        }
        String datee;
        datee = d + "/" + m + "/" + y;
        FileWriter fr = new FileWriter("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt",true);
        PrintWriter pr = new PrintWriter(fr, true);
        pr.println(user+" " + cert + " " + per + " " + (times-1) + " " + datee +" " + month + " " + times + " ");
        pr.close();
    }
    public void newdate(int month, String User) throws Exception
    {
        Date date = new Date();
        int d, m, y, monthh;
        d = date.getDate();
        m = date.getMonth()+1+month;
        y = date.getYear()+1900;
        if(m>12)
        {
            m = m - 12;
            y = y + 1;
        }
        String cdatee;
        cdatee = d + "/" + m + "/" + y;
        String UserName, datee; 
        int cert, times, months;
        float per;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scannn = new Scanner(oldfile);
        while(scannn.hasNext())
        {
            UserName = scannn.next();
            cert = scannn.nextInt();
            per = scannn.nextFloat();
            times = scannn.nextInt();
            datee = scannn.next();
            monthh = scannn.nextInt();
            months = scannn.nextInt();
            if (UserName.equals(User))
            {
                pr.println(UserName+" " + cert + " " + per + " " + (times-1) + " " + cdatee +" " + monthh + " " + times + " ");
            }
            else 
            {
                pr.println(UserName+" " + cert + " " + per + " " + times + " " + datee +" " + monthh + " " + times + " ");
            }
        }
        scannn.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
    }
    public void deletcetr(String Uname) throws Exception
    {
        String UserName, datee; 
        int cert, times, month, months;
        float per;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months =scan.nextInt();
            if (UserName.equals(Uname))
            { }
            else 
            {
                pr.println(UserName+" " + cert + " " + per + " " + times + " " + datee +" " + month + " " + times + " ");
            }
        }
        scan.close();
        fr.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
    }
    public void returnmoney(String Uname) throws Exception
    {
        int x = 0;
        String UserName, datee; 
        int cert, times, month, months;
        float per;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months = scan.nextInt();
            if(UserName.equals(Uname))
            {
                x = 1;
                String FirstName, LastName, userName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
                float Money;
                File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
                File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
                FileWriter fr = new FileWriter(newfile,true);
                PrintWriter pr = new PrintWriter(fr, true);
                Scanner scann = new Scanner(oldfile);
                while(scann.hasNext())
                {
                    FirstName = scann.next();
                    LastName = scann.next();
                    userName = scann.next();
                    Password = scann.next();
                    PhoneNumber = scann.next();
                    IDNumber = scann.next();
                    CardNumber = scann.next();
                    ExpiryDate = scann.next();
                    CVV = scann.next();
                    Money = scann.nextFloat();
                    if (userName.equals(Uname))
                    {
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (cert + Money) + " ");
                    }
                    else 
                    {
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                    }
                }
                scann.close();
                fr.close();
                pr.close();
                oldfile.delete();
                newfile.renameTo(oldfile);  
            }
        }
        scan.close();
        System.out.println(x);
        if(x == 1)
        {
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        oldfile.delete();
        newfile.renameTo(oldfile);
        }
    }
    public void checkpay() throws Exception
    {
        Date date = new Date();
        int d, m, y, month;
        d = date.getDate();
        m = date.getMonth()+1;
        y = date.getYear()+1900;
        String cdatee;
        cdatee = d + "/" + m + "/" + y;
        int x = 0;
        String UserName, datee; 
        int cert, times, months;
        float per;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months = scan.nextInt();
            if(cdatee.equals(datee))
            {
                x = 1;
                String FirstName, LastName, userName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
                float Money;
                File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
                File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
                FileWriter fr = new FileWriter(newfile,true);
                PrintWriter pr = new PrintWriter(fr, true);
                Scanner scann = new Scanner(oldfile);
                while(scann.hasNext())
                {
                    FirstName = scann.next();
                    LastName = scann.next();
                    userName = scann.next();
                    Password = scann.next();
                    PhoneNumber = scann.next();
                    IDNumber = scann.next();
                    CardNumber = scann.next();
                    ExpiryDate = scann.next();
                    CVV = scann.next();
                    Money = scann.nextFloat();
                    if (userName.equals(UserName))
                    {
                        
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (per + Money) + " ");
                    }
                    else 
                    {
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                    }
                }
                scann.close();
                pr.close();
                oldfile.delete();
                newfile.renameTo(oldfile);
            } 
            Data data = new Data();
            if(times != 0 && cdatee.equals(datee))
            {
                data.newdate(month, UserName);
            }
            if(times == 0 && cdatee.equals(datee))
            {
                data.returnmoney(UserName);
                data.deletcetr(UserName);
            }
        }
        scan.close();
        if(x == 1)
        {
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
        oldfile.delete();
        newfile.renameTo(oldfile);
        }
    }
    public boolean Checkloan(String user) throws Exception
    {   
        int x = 1;
        String UserName, datee; 
        int loan, times, month;
        float per;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            loan = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            if(UserName.equals(user))
            {
                x = 0;
                this.UserName = UserName;
                this.loan = loan;
                this.per = per;
                this.times = times;
                this.datee = datee;
                this.month = month;
                break;
            }
            else 
            {
                x = 1;  
            }
        }
        scan.close();
        if(x == 0){return false;}
        else{return true;}
    }
    public void writeloan(String user, int loan,Float per, int times,int month) throws Exception
    {
        Date date = new Date();
        int d, m, y;
        d = date.getDate();
        m = date.getMonth()+1+month;
        y = date.getYear()+1900;
        if(m>12)
        {
            m = m - 12;
            y = y + 1;
        }
        String datee;
        datee = d + "/" + m + "/" + y;
        FileWriter fr = new FileWriter("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt",true);
        PrintWriter pr = new PrintWriter(fr, true);
        pr.println(user+" " + loan + " " + per + " " + (times-1) + " " + datee +" " + month + " ");
        pr.close();
    }
    public void newdateloan(int month, String User) throws Exception
    {
        Date date = new Date();
        int d, m, y, monthh;
        d = date.getDate();
        m = date.getMonth()+1+month;
        y = date.getYear()+1900;
        if(m>12)
        {
            m = m - 12;
            y = y + 1;
        }
        String cdatee;
        cdatee = d + "/" + m + "/" + y;
        String UserName, datee; 
        int loan, times;
        float per;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editt.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scannn = new Scanner(oldfile);
        while(scannn.hasNext())
        {
            UserName = scannn.next();
            loan = scannn.nextInt();
            per = scannn.nextFloat();
            times = scannn.nextInt();
            datee = scannn.next();
            monthh = scannn.nextInt();
            if (UserName.equals(User))
            {
                pr.println(UserName+" " + loan + " " + per + " " + (times-1) + " " + cdatee +" " + monthh + " ");
            }
            else 
            {
                pr.println(UserName+" " + loan + " " + per + " " + times + " " + datee +" " + monthh + " ");
            }
        }
        scannn.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
    }
    public void deletloan(String Uname) throws Exception
    {
        String UserName, datee; 
        int loan, times, month;
        float per;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editt.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scan = new Scanner(oldfile);
        while(scan.hasNext())
        {
            UserName = scan.next();
            loan = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            if (UserName.equals(Uname))
            { }
            else 
            {
                pr.println(UserName+" " + loan + " " + per + " " + times + " " + datee +" " + month + " ");
            }
        }
        scan.close();
        pr.close();
        oldfile.delete();
        newfile.renameTo(oldfile);
    }
    public void checktake() throws Exception
    {
        Date date = new Date();
        int d, m, y, month;
        d = date.getDate();
        m = date.getMonth()+1;
        y = date.getYear()+1900;
        String cdatee;
        cdatee = d + "/" + m + "/" + y;
        int x = 0;
        String UserName, datee; 
        int loan, times;
        float per;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            loan = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            if(cdatee.equals(datee))
            {
                x = 1;
                String FirstName, LastName, userName, Password, PhoneNumber, IDNumber, CardNumber, ExpiryDate, CVV;
                float Money;
                File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\data.txt");
                File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\edit.txt");
                FileWriter fr = new FileWriter(newfile,true);
                PrintWriter pr = new PrintWriter(fr, true);
                Scanner scann = new Scanner(oldfile);
                while(scann.hasNext())
                {
                    FirstName = scann.next();
                    LastName = scann.next();
                    userName = scann.next();
                    Password = scann.next();
                    PhoneNumber = scann.next();
                    IDNumber = scann.next();
                    CardNumber = scann.next();
                    ExpiryDate = scann.next();
                    CVV = scann.next();
                    Money = scann.nextFloat();
                    if (userName.equals(UserName))
                    {
                        
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + (Money - per) + " ");
                    }
                    else 
                    {
                        pr.println(FirstName + " " + LastName + " " + userName + " " + Password + " " + PhoneNumber + " " + IDNumber + " " + CardNumber + " " + ExpiryDate + " " + CVV + " " + Money + " ");
                    }
                }
                scann.close();
                pr.close();
                oldfile.delete();
                newfile.renameTo(oldfile);
            } 
            Data data = new Data();
            if(times != 0 && cdatee.equals(datee))
            {
                data.newdateloan(month, UserName);
            }
            if(times == 0 && cdatee.equals(datee))
            {
                data.deletloan(UserName);
            }
        }
        scan.close();
        System.out.println(x);
        if(x == 1)
        {
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\loan.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editt.txt");
        oldfile.delete();
        newfile.renameTo(oldfile);
        }
    }
    public void deletbreak(String user) throws Exception
    {
        Date date = new Date();
        String cdatee;
        String UserName, datee; 
        int cert, times, months,month;
        float per;
        File oldfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        File newfile = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\editcert.txt");
        FileWriter fr = new FileWriter(newfile,true);
        PrintWriter pr = new PrintWriter(fr, true);
        Scanner scannn = new Scanner(oldfile);
        while(scannn.hasNext())
        {
            UserName = scannn.next();
            cert = scannn.nextInt();
            per = scannn.nextFloat();
            times = scannn.nextInt();
            datee = scannn.next();
            month = scannn.nextInt();
            months = scannn.nextInt();
            if (UserName.equals(user))
            {
            }
            else 
            {
                pr.println(UserName+" " + cert + " " + per + " " + (times - 1 ) + " " + datee +" " + month + " " + months + " ");
            }
        }
        scannn.close();
        fr.close();
        pr.close();
    }
    public void breakcert(String user) throws Exception
    {
        String UserName, datee; 
        int cert = 0, times = 0, month = 0,months = 0;
        float per = 0;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months = scan.nextInt();
            if(UserName.equals(user))
            {
                this.UserName = UserName;
                this.cert = cert;
                this.per = per;
                this.times = times;
                this.datee = datee;
                this.month = month;
                this.months = months;
                break;
            }
        }
        float takes;
        takes = (months - (times + 1)) * per;
        takes = (takes * 70) / 100;
        takes = cert - takes;
        Data d = new Data();
        d.Deposit(takes + cert);
        d.deletbreak(user);
        scan.close();
    }
    public int checkbreak(String user) throws Exception
    {
        String UserName, datee; 
        int cert = 0, times = 0, month = 0,months = 0;
        float per = 0;
        File f = new File("C:\\Users\\Esc\\Documents\\NetBeansProjects\\BankSystem\\src\\Data\\cert.txt");
        Scanner scan = new Scanner(f);
        while(scan.hasNext())
        {
            UserName = scan.next();
            cert = scan.nextInt();
            per = scan.nextFloat();
            times = scan.nextInt();
            datee = scan.next();
            month = scan.nextInt();
            months = scan.nextInt();
            if(UserName.equals(user))
            {
                this.UserName = UserName;
                this.cert = cert;
                this.per = per;
                this.times = times;
                this.datee = datee;
                this.month = month;
                this.months = months;
                break;
            }
        }
        scan.close();
        return (months - (times + 1)) * month ;
    }
}
