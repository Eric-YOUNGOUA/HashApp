package fr.esaip.ir4exo1;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.apache.commons.codec.digest.DigestUtils;
import org.mindrot.jbcrypt.BCrypt;

public class MainActivity extends AppCompatActivity {
EditText saisiePwd;
TextView sha256;
TextView bcrypt;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Prend tout l'espace de l'écran
        EdgeToEdge.enable(this);
        //Affecte le layout à l'activité
        setContentView(R.layout.activity_main);

        //affecte le layout à l'activité
        setContentView(R.layout.activity_main);

        //recuperer widget login
        saisiePwd=findViewById(R.id.saisiePwd);
        sha256=findViewById(R.id.sha);
        bcrypt=findViewById(R.id.resultBcrypt);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void convertir(View v){
        String motDePasseHashSHA256= DigestUtils.sha256Hex(saisiePwd.getText().toString());
        Log.i( "hash", "hash en 256:"+ motDePasseHashSHA256);
        //affectation du mot de passe haché au champ Texte
      sha256.setText(motDePasseHashSHA256);
    }

    public void convertirBcrypt(View v){
        String motDePasseHashBcrypt= BCrypt.hashpw(saisiePwd.getText().toString(),BCrypt.gensalt());
        Log.i("hash", "hash en bcrypt:"+ motDePasseHashBcrypt);
        bcrypt.setText(motDePasseHashBcrypt);
    }
}