package defpackage;

import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class pz4 extends oz4 {
    public static final int E(int i, List list) {
        if (i >= 0 && i <= list.size() - 1) {
            return (list.size() - 1) - i;
        }
        StringBuilder sbO = fbu.o(i, "Element index ", " must be in range [");
        sbO.append(new IntRange(0, list.size() - 1, 1));
        sbO.append("].");
        throw new IndexOutOfBoundsException(sbO.toString());
    }

    public static final int F(int i, List list) {
        if (i >= 0 && i <= list.size()) {
            return list.size() - i;
        }
        StringBuilder sbO = fbu.o(i, "Position index ", " must be in range [");
        sbO.append(new IntRange(0, list.size(), 1));
        sbO.append("].");
        throw new IndexOutOfBoundsException(sbO.toString());
    }
}
