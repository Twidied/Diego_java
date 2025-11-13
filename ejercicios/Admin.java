package  ejercicios;


public class Admin extends User{
    private  String[] username;
    private String[] Permissions;


    public void setPermissions(String[] permission) {
        this.Permissions = permission;
    }

    public void setPermissions(String permission) {
        this.Permissions = new String[] {permission};
    }

    public String showPermissions() {
        var concat = "";
        for (String item : Permissions) {
            concat += item + ",";
        }
        return concat;
    }

    @Override
    public String showInfo() {

        return super.showInfo() + "\nPermisos:
        " +showPermissions();
    }
    
}
