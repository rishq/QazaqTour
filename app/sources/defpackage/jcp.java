package defpackage;

import android.os.Bundle;
import com.alltrails.parks.download.alert.UiAlertParkDownloadStartedSnackbarFragment;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jcp implements c810 {
    public final long a;

    public jcp(long j) {
        this.a = j;
    }

    public final UiAlertParkDownloadStartedSnackbarFragment a() {
        UiAlertParkDownloadStartedSnackbarFragment uiAlertParkDownloadStartedSnackbarFragment = new UiAlertParkDownloadStartedSnackbarFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("ParkDownloadStartedUiAlertSnackbarFragment:park_id", Long.valueOf(this.a));
        uiAlertParkDownloadStartedSnackbarFragment.setArguments(bundle);
        return uiAlertParkDownloadStartedSnackbarFragment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jcp) && q6p.b(this.a, ((jcp) obj).a);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.B("ParkDownloadStartedUiAlertTrigger(parkId=", q6p.d(this.a), ")");
    }
}
