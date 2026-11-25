package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.b;
import com.alltrails.navigator.liveshare.ui.LiveShareExtendEndTimeDialog;
import io.ktor.util.CharsetKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class usa implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;

    public /* synthetic */ usa(String str, byte b) {
        this.b = b;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        String str = this.c;
        switch (b) {
            case 0:
                return CharsetKt.toCharArray(str);
            case 1:
                return CharsetKt.toCharArray(str);
            case 2:
                LiveShareExtendEndTimeDialog liveShareExtendEndTimeDialog = new LiveShareExtendEndTimeDialog();
                Bundle bundle = new Bundle();
                bundle.putString("endTimeString", str);
                liveShareExtendEndTimeDialog.setArguments(bundle);
                return liveShareExtendEndTimeDialog;
            case 3:
                return new bnl(str, null, null);
            case 4:
                int length = str.length();
                return b.d(new vly(4, uny.a(length, length), str), vlf.t);
            case 5:
                int length2 = str.length();
                return b.d(new vly(4, uny.a(length2, length2), str), vlf.t);
            case 6:
                int length3 = str.length();
                return b.d(new vly(4, uny.a(length3, length3), str), vlf.t);
            case 7:
                int length4 = str.length();
                int i = length4 >= 0 ? length4 : 0;
                return b.d(new vly(4, uny.a(i, i), str), vlf.t);
            case 8:
                return Boolean.valueOf((str.length() == 0 ? 1 : 0) ^ 1);
            default:
                return Boolean.valueOf(str != null);
        }
    }
}
