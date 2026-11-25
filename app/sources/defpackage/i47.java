package defpackage;

import android.database.DataSetObserver;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i47 extends DataSetObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i47(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spx spxVar = (spx) obj;
                spxVar.b = true;
                spxVar.notifyDataSetChanged();
                break;
            case 1:
                tmi tmiVar = (tmi) obj;
                if (tmiVar.z.isShowing()) {
                    tmiVar.a();
                }
                break;
            case 2:
                ((x4y) obj).i();
                break;
            default:
                ((lm20) obj).e();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                spx spxVar = (spx) obj;
                spxVar.b = false;
                spxVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((tmi) obj).dismiss();
                break;
            case 2:
                ((x4y) obj).i();
                break;
            default:
                ((lm20) obj).e();
                break;
        }
    }
}
