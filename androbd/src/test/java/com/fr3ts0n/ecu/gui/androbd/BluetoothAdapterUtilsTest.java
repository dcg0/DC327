package com.fr3ts0n.ecu.gui.androbd;

import android.os.Build;

import androidx.annotation.RequiresApi;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;

public class BluetoothAdapterUtilsTest
{
    @Test
    public void isAdapterEnabled_returnsFalseWhenAdapterIsMissing()
    {
        assertFalse(BluetoothAdapterUtils.isAdapterEnabled(null));
    }

    @Test
    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    public void getAvailableBleScanner_returnsNullWhenAdapterIsMissing()
    {
        assertNull(BluetoothAdapterUtils.getAvailableBleScanner(null));
    }
}
