package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public interface klu {
    Long a();

    default String b() {
        if (this instanceof ilu) {
            return ((ilu) this).a.c.c;
        }
        if (this instanceof jlu) {
            String name = ((jlu) this).a.getName();
            if (name != null) {
                return name;
            }
        } else {
            if (!(this instanceof flu)) {
                if (this instanceof hlu) {
                    return ((hlu) this).a.c.c;
                }
                if (this instanceof glu) {
                    return ((glu) this).a.a.b;
                }
                if (this instanceof elu) {
                    return ((elu) this).a.a.b;
                }
                k530.a();
                return null;
            }
            String name2 = ((flu) this).a.getName();
            if (name2 != null) {
                return name2;
            }
        }
        return "";
    }

    vie c();

    rlu getId();
}
