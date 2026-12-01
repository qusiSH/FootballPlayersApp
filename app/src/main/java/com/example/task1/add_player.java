
package com.example.task1;

import android.app.DatePickerDialog;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.task1.databinding.ActivityAddPlayerBinding;

import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class add_player extends AppCompatActivity {

    private ActivityAddPlayerBinding binding;
    private ViewModel viewModel;

    private Bitmap selectedPhoto;
    private List<team> teams = new ArrayList<>();

    private ActivityResultLauncher<String> imagePicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityAddPlayerBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(ViewModel.class);

        imagePicker = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        loadSelectedImage(uri);
                    }
                }
        );

        binding.btnChooseImage.setOnClickListener(v ->
                imagePicker.launch("image/*")
        );

        binding.etDateOfBirth.setOnClickListener(v -> showDatePicker());

        loadTeams();

        binding.btnSavePlayer.setOnClickListener(v -> savePlayer());
    }

    private void loadSelectedImage(Uri uri) {
        try {
            InputStream inputStream =
                    getContentResolver().openInputStream(uri);

            if (inputStream != null) {
                selectedPhoto = BitmapFactory.decodeStream(inputStream);
                inputStream.close();

                if (selectedPhoto != null) {
                    binding.playerImage.setImageBitmap(selectedPhoto);
                }
            }

        } catch (Exception e) {
            Toast.makeText(this,
                    "Could not load image",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    String date = String.format(
                            Locale.getDefault(),
                            "%02d/%02d/%04d",
                            dayOfMonth,
                            month + 1,
                            year
                    );

                    binding.etDateOfBirth.setText(date);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        dialog.show();
    }

    private void loadTeams() {
        viewModel.getAllTeams().observe(this, teamList -> {

            if (teamList != null) {
                teams = teamList;

                List<String> teamNames = new ArrayList<>();

                for (team currentTeam : teams) {
                    teamNames.add(currentTeam.getName());
                }

                ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        teamNames
                );

                adapter.setDropDownViewResource(
                        android.R.layout.simple_spinner_dropdown_item
                );

                binding.spTeam.setAdapter(adapter);
            }
        });
    }

    private void savePlayer() {

        String name = binding.etPlayerName.getText().toString().trim();
        String shirtText = binding.etShirtNo.getText().toString().trim();
        String dateText = binding.etDateOfBirth.getText().toString().trim();

        if (name.isEmpty()) {
            binding.etPlayerName.setError("Enter player name");
            return;
        }

        if (shirtText.isEmpty()) {
            binding.etShirtNo.setError("Enter shirt number");
            return;
        }

        if (dateText.isEmpty()) {
            binding.etDateOfBirth.setError("Select date of birth");
            return;
        }

        if (teams.isEmpty()) {
            Toast.makeText(this,
                    "Please add a team first",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int shirtNumber;

        try {
            shirtNumber = Integer.parseInt(shirtText);
        } catch (NumberFormatException e) {
            binding.etShirtNo.setError("Invalid shirt number");
            return;
        }

        Date dateOfBirth;

        try {
            SimpleDateFormat formatter =
                    new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

            formatter.setLenient(false);
            dateOfBirth = formatter.parse(dateText);

        } catch (ParseException e) {
            binding.etDateOfBirth.setError("Invalid date");
            return;
        }

        int selectedPosition = binding.spTeam.getSelectedItemPosition();

        if (selectedPosition < 0 || selectedPosition >= teams.size()) {
            Toast.makeText(this,
                    "Please select a team",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        team selectedTeam = teams.get(selectedPosition);

        Player player = new Player(
                name,
                shirtNumber,
                dateOfBirth,
                selectedTeam.getId(),
                selectedPhoto
        );

        viewModel.insertPlayer(player);

        Toast.makeText(this,
                "Player added successfully",
                Toast.LENGTH_SHORT).show();

        finish();
    }
}
