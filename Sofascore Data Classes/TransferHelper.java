package com.appnet.android.football.sofa.helper;

import android.content.res.Resources;
import com.footballtv.footballlivescore.R;

public final class TransferHelper {
    public static String getTransferType(Resources resources, int i) {
        return resources.getString(i == 1 ? R.string.transfer_type_loan : i == 2 ? R.string.transfer_type_end_of_loan : R.string.transfer_type_default);
    }
}
