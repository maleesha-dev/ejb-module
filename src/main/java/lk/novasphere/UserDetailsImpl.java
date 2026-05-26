package lk.novasphere;

import jakarta.ejb.Stateless;
import lk.novasphere.ejb.remote.UserDetails;

@Stateless
public class UserDetailsImpl implements UserDetails {
    @Override
    public String getUsername() {
        return "Maleesha";
    }

    @Override
    public String getEmail() {
        return "maleeshahir@gmail.com";
    }
}
