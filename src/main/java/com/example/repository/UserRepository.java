//repository layer ek esi layer hai jo database se interact karti hai aur
// data ko retrieve ya save karti hai. Is layer mein hum database connection
// aur queries ko handle karte hain. UserRepository class mein humne
// DatabaseConnection ka use kiya hai jisse hum users ko retrieve aur save
// kar sakte hain.
package com.example.repository;

import com.example.db.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {
    private DatabaseConnection db;

    public UserRepository(DatabaseConnection db) {
        this.db = db;
    }

    public List<String> findAll() {
        return db.getUsers();
    }

    public void save(String user) {
        db.addUser(user);
    }
}