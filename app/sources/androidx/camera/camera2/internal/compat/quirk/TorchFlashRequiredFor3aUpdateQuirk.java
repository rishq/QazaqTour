package androidx.camera.camera2.internal.compat.quirk;

import defpackage.g24;
import defpackage.tur;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements tur {
    public static final List b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");
    public final g24 a;

    public TorchFlashRequiredFor3aUpdateQuirk(g24 g24Var) {
        this.a = g24Var;
    }
}
