package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class k50 {
    public static ArrayList a() {
        s50 s50Var = s50.MapBoxUpgradeAndMapDownloaderRefactor2024;
        s50Var.getClass();
        wra<y50> entries = y50.getEntries();
        ArrayList arrayList = new ArrayList();
        for (y50 y50Var : entries) {
            t50 supportLevel = y50Var.getSupportLevel();
            supportLevel.getClass();
            boolean z = s50Var.compareTo(supportLevel.a) >= 0;
            s50 s50Var2 = supportLevel.b;
            boolean z2 = s50Var2 == null || s50Var.compareTo(s50Var2) < 0;
            if (!z || !z2) {
                y50Var = null;
            }
            if (y50Var != null) {
                arrayList.add(y50Var);
            }
        }
        return arrayList;
    }

    public static y50 b(String str) {
        Object next;
        str.getClass();
        Iterator<E> it = y50.getEntries().iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((y50) next).getHistoricalUIDList().contains(str)) {
                return (y50) next;
            }
        }
        next = null;
        return (y50) next;
    }
}
