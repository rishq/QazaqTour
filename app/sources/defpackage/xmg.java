package defpackage;

import android.content.ClipData;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xmg extends InputConnectionWrapper {
    public final /* synthetic */ mqe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmg(InputConnection inputConnection, mqe mqeVar) {
        super(inputConnection, false);
        this.a = mqeVar;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        tb6 sb6Var;
        ecf ecfVar = inputContentInfo == null ? null : new ecf((Object) new ymg((Object) inputContentInfo, (byte) 0), (byte) 3);
        nl1 nl1Var = (nl1) this.a.c;
        if ((i & 1) != 0) {
            try {
                ((InputContentInfo) ((ymg) ecfVar.c).c).requestPermission();
                InputContentInfo inputContentInfo2 = (InputContentInfo) ((ymg) ecfVar.c).c;
                bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle2.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", inputContentInfo2);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
            }
        } else {
            bundle2 = bundle;
        }
        InputContentInfo inputContentInfo3 = (InputContentInfo) ((ymg) ecfVar.c).c;
        ClipData clipData = new ClipData(inputContentInfo3.getDescription(), new ClipData.Item(inputContentInfo3.getContentUri()));
        if (Build.VERSION.SDK_INT >= 31) {
            sb6Var = new sb6(clipData, 2);
        } else {
            ub6 ub6Var = new ub6();
            ub6Var.b = clipData;
            ub6Var.c = (byte) 2;
            sb6Var = ub6Var;
        }
        sb6Var.b(inputContentInfo3.getLinkUri());
        sb6Var.setExtras(bundle2);
        if (tj20.j(nl1Var, sb6Var.build()) == null) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
