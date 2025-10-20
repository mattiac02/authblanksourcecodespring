I recently started to learn spring and I found very hard to have a custum user authentication so I made this project.

This is a Maven Project with working spring security authentication that uses username and hashed password from a table called usertable that assing to each user one or more role.
The password is hashed with bcrypt. 

The database has 4 columns:
-username -> Varchar(255) and Primary key
-password -> Varchar(255)
-admin -> boolean
-is_user -> booelan (The column can't be called "user" because is a reserved word in postgres)

Each row represents a user and the Tinyint column assigns to that user a role: true the user has that role, false the user doesn't have that role.
A user can have multiple roles.
Examples of users currently in the database:

username | admin    | password         | is_user
admin_u  | true     |   pass_hash      |  false
user_u   | false    |   pass_hash      |  true
both_u   | true     |   pass_hash      |  true

You can recreate the database with this data:
"username","admin","password","is_user"
"admin_u",True,"$2b$12$o0AAT.M6Nvp6Mix.DHdOfeId4BzmhBjYuKm8h6SoOSREFtU9RydQu",False
"both_u",True,"$2b$12$QE08Kg2UEoHYv5tQpai6ROvyOROvP6s8dT5vBARCVBNMIB6a.7jLu",True
"user_u",False,"$2b$12$KiY0UlujEEfKutt3Zpv2B.WO1ud8KNmv1hZ6.4XuJbmEFtj/IHNRu",True

Every user has "password" as password

The first row is a user that has the admin role only, has "admin_u" as a username.
The first row is a user that has the user role only, has "user_u" as a username.
The third row is a user that has both the role admin and user and has "both_u" as username

As for now the project forces you to log in and if you log in with an account that has the admin role as true you will be redirectd to the /admin route otherwise to /loginsuccess
and now I will modify the code to add another role.

To add a role simply add a new boolean column called with the name of the role you want to add and edit the .java file to integrate the change, here is an example.
We will add a role called "moderator" and we will redirect users with that role to /moderator page so:
1. Add a boolean var in the object UserObj called moderator with a getter method and the correct @Column settings -> @Column(name = "moderator", nullable = false)
2. Add a column in the table called moderator like the @Column settings
3. Edit CustomUserDeatilsService.java by adding the line if (user.isModerator()) authorities.add(new SimpleGrantedAuthority("ROLE_MODERATOR")); below the other role grants
   Now the logged user will have the moderator role
4. Now we need to add a redirect to the moderator page /moderator, create the moderator.html page in templates
4. add the route in the UserController.java file:
    @GetMapping("/moderator")
    public String moderator() {
        return "moderator";
    }
5. Edit the SecurityConfiguration.java file to add the correct if condition:
    if(authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_MODERATOR"))){
        redirectURL = "/moderator";
    }
6. Done

Now if you have a user that has the moderator role to true and is not an admin it should get redirected in the moderator page and now the project supports a new role.

Now the table is:

username    | admin    | password         | is_user | moderator
admin_u     | true     |   pass_hash      |  false  | false
user_u      | false    |   pass_hash      |  true   | false
both_u      | true     |   pass_hash      |  true   | false
moderator_u | false    |   pass_hash      |  false  | true

and if we log in with moderator_u we will be redirect to the moderator page.
To remove a role simply remove the column of the role you want to remove and delete the code that integrate that role in the files cited above.

I hope this is useful.