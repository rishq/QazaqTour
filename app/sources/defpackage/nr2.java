package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nr2 {
    public String a;
    public List b;

    public nr2(byte b) {
        switch (b) {
            case 1:
                this.a = "";
                this.b = new ArrayList();
                break;
        }
    }

    public or2 a() {
        List list = this.b;
        if (list != null) {
            return new or2(list, this.a);
        }
        k530.f("Missing required properties: files");
        return null;
    }

    public lfj b() {
        return new lfj(this.a, Collections.unmodifiableList(this.b));
    }

    public void c(List list) {
        if (list != null) {
            this.b = list;
        } else {
            k530.j("Null files");
        }
    }

    public void d(String str) {
        this.a = str;
    }
}
