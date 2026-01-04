package k0;

import android.util.Log;

public final class f implements g {
    public void onDiagnosticReceived(int i2, Object obj) {
        String str;
        if (i2 == 1) {
            str = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
        } else if (i2 == 2) {
            str = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
        } else if (i2 == 3) {
            str = "DIAGNOSTIC_REF_PROFILE_EXISTS";
        } else if (i2 == 4) {
            str = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
        } else if (i2 != 5) {
            str = "";
        } else {
            str = "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
        }
        Log.d("ProfileInstaller", str);
    }

    public void onResultReceived(int i2, Object obj) {
        String str;
        switch (i2) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
            default:
                str = "";
                break;
        }
        if (i2 == 6 || i2 == 7 || i2 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
    }
}
