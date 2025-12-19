package entity;


public class ScrumMaster extends User {
    public ScrumMaster(String id, String name, String username, String email, String passwordHash) {
    super(id, name, username, email, passwordHash, Role.SCRUMMASTER);
}

}
