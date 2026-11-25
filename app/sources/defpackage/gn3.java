package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.gms.ads.internal.util.zzba;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gn3 implements oop, c660 {
    public final Context b;

    public gn3(Context context) {
        context.getClass();
        this.b = context;
    }

    public Application a() {
        Context context = this.b;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if (applicationContext instanceof Application) {
            return (Application) applicationContext;
        }
        return null;
    }

    public String b(int i) {
        try {
            Context context = this.b;
            context.getClass();
            String resourceName = context.getResources().getResourceName(i);
            resourceName.getClass();
            return resourceName;
        } catch (Resources.NotFoundException unused) {
            return String.valueOf(i);
        }
    }

    @Override // defpackage.c660
    public /* bridge */ /* synthetic */ void c(Object obj) {
        if (((Boolean) wb40.j.e()).booleanValue()) {
            wgj.Y(this.b);
        }
    }

    public Set d(Set set) {
        byte b;
        set.getClass();
        try {
            ect ectVar = gct.c;
            ArrayList arrayList = new ArrayList();
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : set) {
                if (hashSet.add(((qt) obj).a)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (true) {
                b = 0;
                if (!it.hasNext()) {
                    break;
                }
                qt qtVar = (qt) it.next();
                if (qtVar == null) {
                    b = -1;
                } else if (!(qtVar instanceof nt)) {
                    b = qtVar instanceof ot ? (byte) 1 : (byte) -2;
                }
                if (b == 0) {
                    Cursor cursorQuery = this.b.getContentResolver().query(Uri.parse(((nt) qtVar).d), new String[]{"datetaken"}, null, null, null);
                    if (cursorQuery != null) {
                        if (cursorQuery.moveToFirst()) {
                            int columnIndex = cursorQuery.getColumnIndex("datetaken");
                            if (columnIndex == -1) {
                                cursorQuery.close();
                            } else {
                                arrayList.add(new Pair(qtVar, Long.valueOf(cursorQuery.getLong(columnIndex))));
                            }
                        }
                        cursorQuery.close();
                    } else {
                        arrayList.add(new Pair(qtVar, 0L));
                    }
                } else if (b == 1) {
                    arrayList.add(new Pair(qtVar, Long.valueOf(((ot) qtVar).e)));
                }
            }
            List listB0 = CollectionsKt.B0(arrayList, new lsw(b));
            ArrayList arrayList3 = new ArrayList(jz4.q(10, listB0));
            Iterator it2 = listB0.iterator();
            while (it2.hasNext()) {
                arrayList3.add((qt) ((Pair) it2.next()).b);
            }
            return CollectionsKt.Q0(arrayList3);
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
            return set;
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        if (((Boolean) wb40.h.e()).booleanValue() && (th instanceof zzba)) {
            wgj.Y(this.b);
        }
    }

    public /* synthetic */ gn3(Context context, boolean z) {
        this.b = context;
    }
}
