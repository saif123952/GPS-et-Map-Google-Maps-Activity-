package com.example.lab11;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap googleMapInstance;
    private Marker userLocationMarker;
    private static final int LOCATION_PERMISSION_CODE = 200;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialisation de la carte
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map_container);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.googleMapInstance = googleMap;

        // Configuration initiale (Position par défaut : Paris au lieu de Sydney pour changer)
        LatLng defaultLocation = new LatLng(48.8566, 2.3522);
        googleMapInstance.moveCamera(CameraUpdateFactory.newLatLngZoom(defaultLocation, 10f));
        
        Toast.makeText(this, "Explorateur de carte prêt", Toast.LENGTH_SHORT).show();

        initiateLocationTracking();
    }

    private void initiateLocationTracking() {
        LocationManager gpsServiceManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED 
                && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            
            ActivityCompat.requestPermissions(this, 
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION}, 
                    LOCATION_PERMISSION_CODE);
            return;
        }

        gpsServiceManager.requestLocationUpdates(
                LocationManager.NETWORK_PROVIDER,
                2000, // minTime (ms)
                10,   // minDistance (m)
                new LocationListener() {
                    @Override
                    public void onLocationChanged(@NonNull Location location) {
                        updateMapMarker(location);
                    }

                    @Override
                    public void onProviderDisabled(@NonNull String provider) {
                        showGpsDisabledDialog();
                    }

                    @Override
                    public void onProviderEnabled(@NonNull String provider) {}

                    @Override
                    public void onStatusChanged(String provider, int status, Bundle extras) {}
                }
        );
    }

    private void updateMapMarker(Location location) {
        LatLng currentCoords = new LatLng(location.getLatitude(), location.getLongitude());

        if (userLocationMarker == null) {
            userLocationMarker = googleMapInstance.addMarker(new MarkerOptions()
                    .position(currentCoords)
                    .title("Ma position actuelle"));
        } else {
            userLocationMarker.setPosition(currentCoords);
        }

        // Animation fluide de la caméra
        googleMapInstance.animateCamera(CameraUpdateFactory.newLatLngZoom(currentCoords, 16f));
        
        Toast.makeText(getApplicationContext(), 
                "Coordonnées : " + location.getLatitude() + ", " + location.getLongitude(), 
                Toast.LENGTH_SHORT).show();
    }

    private void showGpsDisabledDialog() {
        new AlertDialog.Builder(this)
                .setMessage(R.string.enable_gps_prompt)
                .setCancelable(false)
                .setPositiveButton(R.string.positive_btn, (dialog, id) -> 
                        startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)))
                .setNegativeButton(R.string.negative_btn, (dialog, id) -> dialog.cancel())
                .create()
                .show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                Toast.makeText(this, "Accès localisation autorisé", Toast.LENGTH_SHORT).show();
                initiateLocationTracking();
            } else {
                Toast.makeText(this, "Accès refusé", Toast.LENGTH_LONG).show();
            }
        }
    }
}
