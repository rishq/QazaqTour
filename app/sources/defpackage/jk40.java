package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import com.qazaqtour.qazaqtour.R;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jk40 extends f000 {
    public final Map f;
    public final Activity g;
    public final String h;
    public final long i;
    public final long j;
    public final String k;
    public final String l;

    public jk40(gt40 gt40Var, Map map) {
        long j;
        super(gt40Var, "createCalendarEvent", (byte) 12);
        this.f = map;
        this.g = gt40Var.e();
        this.h = Y("description");
        this.k = Y("summary");
        String str = (String) map.get("start_ticks");
        long j2 = -1;
        if (str == null) {
            j = -1;
        } else {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
                j = -1;
            }
        }
        this.i = j;
        String str2 = (String) this.f.get("end_ticks");
        if (str2 != null) {
            try {
                j2 = Long.parseLong(str2);
            } catch (NumberFormatException unused2) {
            }
        }
        this.j = j2;
        this.l = Y("location");
    }

    public final String Y(String str) {
        Map map = this.f;
        return TextUtils.isEmpty((CharSequence) map.get(str)) ? "" : (String) map.get(str);
    }

    @Override // defpackage.f000, defpackage.ka50
    public final void i() {
        Activity activity = this.g;
        if (activity == null) {
            O("Activity context is not available.");
            return;
        }
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        Intent type = new Intent("android.intent.action.INSERT").setType("vnd.android.cursor.dir/event");
        cn1.y(type, "Intent can not be null");
        if (activity.getPackageManager().queryIntentActivities(type, 0).isEmpty()) {
            O("This feature is not available on the device.");
            return;
        }
        AlertDialog.Builder builderJ = m170.j(activity);
        Resources resourcesB = g470Var.g.b();
        builderJ.setTitle(resourcesB != null ? resourcesB.getString(R.string.s5) : "Create calendar event");
        builderJ.setMessage(resourcesB != null ? resourcesB.getString(R.string.s6) : "Allow Ad to create a calendar event?");
        builderJ.setPositiveButton(resourcesB != null ? resourcesB.getString(R.string.s3) : "Accept", new ik40(this, (byte) 0));
        builderJ.setNegativeButton(resourcesB != null ? resourcesB.getString(R.string.s4) : "Decline", new ik40(this, (byte) 1));
        builderJ.create().show();
    }
}
