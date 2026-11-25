package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tk6 extends vk6 {
    public final egh a;

    public tk6(egh eghVar) {
        this.a = eghVar;
    }

    @Override // defpackage.vk6
    public final egh a(List list) {
        list.getClass();
        return this.a;
    }

    public final egh b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof tk6) && ((tk6) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
