package banat.nour.nourbanatapplication.ViewModel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import java.util.List;

import banat.nour.nourbanatapplication.Model.MyUserTable.MyUser;
import banat.nour.nourbanatapplication.Model.mytasksTable.MyTask;
import banat.nour.nourbanatapplication.repositories.TaskRepository;
import banat.nour.nourbanatapplication.repositories.UserRepository;

public class UserViewModel extends AndroidViewModel {
    public UserRepository repository;
    public LiveData<List<MyUser>> allUsers;
    public UserViewModel userViewModel ;
    public UserViewModel(@NonNull Application application) {
        super(application);
        repository = new UserRepository(application);

    }
    public LiveData<MyUser> registerUser (MyUser user ){return repository.registerUser(user) ; }


    public LiveData<MyUser> login(String email, String password) {
        return repository.login(email, password);
    }
    /**
    userViewModel.registerUser(user).observe(this , user ->{
        if ( user != null ){
            String welcomeMsg = "Registration successful! " ;
            if (user.get)
        }
    });
     */






}
