package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mk50 implements om50 {
    public final /* synthetic */ byte a;
    public final pp40 b;
    public final Context c;

    public /* synthetic */ mk50(Context context, pp40 pp40Var, byte b) {
        this.a = b;
        this.c = context;
        this.b = pp40Var;
    }

    public Intent a() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.Fa)).booleanValue();
        Context context = this.c;
        return (!zBooleanValue || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
    }

    @Override // defpackage.om50
    public final int b() {
        switch (this.a) {
            case 0:
                return 61;
            case 1:
                return 13;
            case 2:
                return 14;
            case 3:
                return 18;
            case 4:
                return 57;
            case 5:
                return 37;
            case 6:
                return 59;
            case 7:
                return 38;
            default:
                return 39;
        }
    }

    @Override // defpackage.om50
    public final lpi g() {
        byte b = this.a;
        pp40 pp40Var = this.b;
        switch (b) {
            case 0:
                if (!((Boolean) qb40.d.c.a(xa40.vc)).booleanValue()) {
                    return ha50.e(new pk50(null, false, (byte) 0));
                }
                ContentResolver contentResolver = this.c.getContentResolver();
                return contentResolver == null ? ha50.e(new pk50(null, false, (byte) 0)) : pp40Var.b(new mh9(contentResolver, (byte) 17));
            case 1:
                return pp40Var.b(new mh9(this, (byte) 20));
            case 2:
                return pp40Var.b(new mh9(this, (byte) 21));
            case 3:
                return pp40Var.b(new mh9(this, (byte) 23));
            case 4:
                return pp40Var.b(new mh9(this, (byte) 24));
            case 5:
                return pp40Var.b(new im50(this, (byte) 2));
            case 6:
                return ((Boolean) wb40.b.e()).booleanValue() ? pp40Var.b(new im50(this, (byte) 3)) : ha50.e(new tm50(-1, -1));
            case 7:
                return pp40Var.b(new im50(this, (byte) 4));
            default:
                return pp40Var.b(new im50(this, (byte) 5));
        }
    }

    public /* synthetic */ mk50(pp40 pp40Var, Context context, byte b) {
        this.a = b;
        this.b = pp40Var;
        this.c = context;
    }
}
