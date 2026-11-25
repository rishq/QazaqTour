package defpackage;

import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lax {
    public static final Regex a = new Regex("mmcblk\\d+.*");
    public static final Regex b = new Regex("(sd|vd)[a-z]{1,2}\\d*|nvme\\d+n\\d+.*|mtdblock\\d+");
}
