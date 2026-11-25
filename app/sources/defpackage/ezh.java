package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ezh implements Comparator {
    public final /* synthetic */ byte b;
    public final /* synthetic */ b c;

    public /* synthetic */ ezh(b bVar, byte b) {
        this.b = b;
        this.c = bVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        b bVar = this.c;
        switch (b) {
            case 0:
                return Integer.valueOf(bVar.a(((nzh) obj).getKey())).compareTo(Integer.valueOf(bVar.a(((nzh) obj2).getKey())));
            case 1:
                return Integer.valueOf(bVar.a(((nzh) obj).getKey())).compareTo(Integer.valueOf(bVar.a(((nzh) obj2).getKey())));
            case 2:
                return Integer.valueOf(bVar.a(((nzh) obj2).getKey())).compareTo(Integer.valueOf(bVar.a(((nzh) obj).getKey())));
            default:
                return Integer.valueOf(bVar.a(((nzh) obj2).getKey())).compareTo(Integer.valueOf(bVar.a(((nzh) obj).getKey())));
        }
    }
}
