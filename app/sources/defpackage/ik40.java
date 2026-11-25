package defpackage;

import android.content.DialogInterface;
import android.content.Intent;
import android.provider.CalendarContract;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ik40 implements DialogInterface.OnClickListener {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jk40 c;

    public /* synthetic */ ik40(jk40 jk40Var, byte b) {
        this.b = b;
        this.c = jk40Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        byte b = this.b;
        jk40 jk40Var = this.c;
        switch (b) {
            case 0:
                Intent data = new Intent("android.intent.action.EDIT").setData(CalendarContract.Events.CONTENT_URI);
                data.putExtra(LinkHeader.Parameters.Title, jk40Var.h);
                data.putExtra("eventLocation", jk40Var.l);
                data.putExtra("description", jk40Var.k);
                long j = jk40Var.i;
                if (j > -1) {
                    data.putExtra("beginTime", j);
                }
                long j2 = jk40Var.j;
                if (j2 > -1) {
                    data.putExtra("endTime", j2);
                }
                data.setFlags(268435456);
                m170 m170Var = g470.A.c;
                m170.p(jk40Var.g, data);
                break;
            default:
                jk40Var.O("Operation denied by user.");
                break;
        }
    }
}
