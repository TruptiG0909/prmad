package com.androidstudio.pr20que12345;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import java.util.Set;

public class MainActivity extends AppCompatActivity {

    BluetoothAdapter bluetoothAdapter;
    WifiManager wifiManager;

    Button btnBluetoothOn, btnPaired, btnWifiOn, btnWifiStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        wifiManager = (WifiManager) getApplicationContext()
                .getSystemService(Context.WIFI_SERVICE);

        btnBluetoothOn = findViewById(R.id.btnBluetoothOn);
        btnPaired = findViewById(R.id.btnPaired);
        btnWifiOn = findViewById(R.id.btnWifiOn);
        btnWifiStatus = findViewById(R.id.btnWifiStatus);

        // 🔵 Turn Bluetooth ON
        btnBluetoothOn.setOnClickListener(v -> {
            if (bluetoothAdapter != null && !bluetoothAdapter.isEnabled()) {
                Intent enableBtIntent =
                        new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivity(enableBtIntent);
            } else {
                Toast.makeText(this,
                        "Bluetooth Already ON",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 🔵 Show Paired Devices
        btnPaired.setOnClickListener(v -> {
            if (bluetoothAdapter != null) {
                if (ActivityCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) != PackageManager.PERMISSION_GRANTED) {
                    // TODO: Consider calling
                    //    ActivityCompat#requestPermissions
                    // here to request the missing permissions, and then overriding
                    //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
                    //                                          int[] grantResults)
                    // to handle the case where the user grants the permission. See the documentation
                    // for ActivityCompat#requestPermissions for more details.
                    return;
                }
                Set<BluetoothDevice> pairedDevices =
                        bluetoothAdapter.getBondedDevices();

                for (BluetoothDevice device : pairedDevices) {
                    Toast.makeText(this, device.getName(), Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 📶 Turn WiFi ON
        btnWifiOn.setOnClickListener(v -> {
            wifiManager.setWifiEnabled(true);
            Toast.makeText(this,
                    "WiFi Enabled",
                    Toast.LENGTH_SHORT).show();
        });

        // 📶 Check WiFi Status
        btnWifiStatus.setOnClickListener(v -> {
            if (wifiManager.isWifiEnabled()) {
                Toast.makeText(this,
                        "WiFi is ON",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this,
                        "WiFi is OFF",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
