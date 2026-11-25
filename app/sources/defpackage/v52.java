package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class v52 implements Sequence {
    public final /* synthetic */ byte a;
    public final Object b;

    public v52() {
        this.a = (byte) 4;
        this.b = new ArrayList();
    }

    public void c(Object obj, String str) {
        ((ArrayList) this.b).add(new bc20(str, obj));
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return cn3.g0((Object[]) obj);
            case 1:
                return new zci(this);
            case 2:
                return new ulv(obj, (byte) 0);
            case 3:
                return new yci((CharSequence) obj);
            default:
                return ((ArrayList) obj).iterator();
        }
    }

    public /* synthetic */ v52(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
