package defpackage;

import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class h47 extends ContentObserver {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h47(spx spxVar) {
        super(new Handler());
        this.a = (byte) 0;
        this.b = spxVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        Cursor cursor;
        switch (this.a) {
            case 0:
                spx spxVar = (spx) this.b;
                if (!spxVar.c || (cursor = spxVar.d) == null || cursor.isClosed()) {
                    return;
                }
                spxVar.b = spxVar.d.requery();
                return;
            case 1:
                ((AtomicBoolean) ((cf7) this.b).c).set(true);
                return;
            default:
                mg60 mg60Var = (mg60) this.b;
                synchronized (mg60Var.f) {
                    mg60Var.g = null;
                    mg60Var.d.run();
                    break;
                }
                synchronized (mg60Var) {
                    try {
                        Iterator it = mg60Var.h.iterator();
                        if (it.hasNext()) {
                            if (it.next() != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h47(Object obj, byte b) {
        super(null);
        this.a = b;
        this.b = obj;
    }
}
