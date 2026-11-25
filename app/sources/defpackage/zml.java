package defpackage;

import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zml implements Comparable {
    public final String b;
    public final String c;

    public zml(String str) {
        List listF0;
        str.getClass();
        List listH = new Regex("/").h(0, str);
        if (listH.isEmpty()) {
            listF0 = y9a.b;
        } else {
            ListIterator listIterator = listH.listIterator(listH.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listF0 = CollectionsKt.F0(listIterator.nextIndex() + 1, listH);
                }
            }
            listF0 = y9a.b;
        }
        this.b = (String) listF0.get(0);
        this.c = (String) listF0.get(1);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zml zmlVar = (zml) obj;
        zmlVar.getClass();
        int i = Intrinsics.f(this.b, zmlVar.b) ? 2 : 0;
        return Intrinsics.f(this.c, zmlVar.c) ? i + 1 : i;
    }
}
