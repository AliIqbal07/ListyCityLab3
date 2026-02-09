package com.example.listycitylab3;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

public class AddCityFragment extends DialogFragment{
    private EditText cityName;
    private EditText provinceName;
    private AddCityDialogListener listener;
    private City selectedCity;
    public interface AddCityDialogListener {
        void addCity(City city);
        void updateCity (City city);
    }

    @Override
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AddCityDialogListener){
            listener = (AddCityDialogListener) context;
        } else{
            throw new RuntimeException(context + "must implement AddCityDialogListener");
        }
    }
    public static AddCityFragment newInstance(City city) {
        Bundle args = new Bundle();
        args.putSerializable("city", city);
        AddCityFragment fragment = new AddCityFragment();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.fragment_add_city, null);
        cityName = view.findViewById(R.id.edit_text_city_text);
        provinceName = view.findViewById(R.id.edit_text_province_text);
        if (getArguments() != null) {
            selectedCity = (City) getArguments().getSerializable("city");
            cityName.setText(selectedCity.getName());
            provinceName.setText(selectedCity.getProvince());
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        return builder
                .setView(view)
                .setTitle(selectedCity == null ? "Add City" : "Edit City")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("OK", (dialog, which) -> {
                    String name = cityName.getText().toString();
                    String province = provinceName.getText().toString();
                    if (selectedCity != null) {
                        selectedCity.setName(name);
                        selectedCity.setProvince(province);
                        listener.updateCity(selectedCity);
                    } else {
                        listener.addCity(new City(name, province));
                    }
                }).create();
    }

}
