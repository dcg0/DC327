package com.fr3ts0n.ecu.gui.androbd;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.os.Build;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/** Small guards for Bluetooth APIs that may be unavailable on a device. */
final class BluetoothAdapterUtils
{
    private BluetoothAdapterUtils()
    {
    }

    @SuppressLint("MissingPermission") // Callers check the required Bluetooth permissions first.
    static boolean isAdapterEnabled(@Nullable BluetoothAdapter adapter)
    {
        return adapter != null && adapter.isEnabled();
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Nullable
    @SuppressLint("MissingPermission") // Callers check the required Bluetooth permissions first.
    static BluetoothLeScanner getAvailableBleScanner(@Nullable BluetoothAdapter adapter)
    {
        return isAdapterEnabled(adapter) ? adapter.getBluetoothLeScanner() : null;
    }
}
