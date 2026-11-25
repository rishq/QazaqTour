package defpackage;

import androidx.compose.ui.node.Owner;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class evh {
    public static final m39 a = eo1.e();

    public static final Owner a(bvh bvhVar) {
        Owner owner = bvhVar.o;
        if (owner != null) {
            return owner;
        }
        throw u.y("LayoutNode should be attached to an owner");
    }
}
