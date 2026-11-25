package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class zzkb extends IOException {
    public static zzkb a() {
        return new zzkb("Protocol message had invalid UTF-8.");
    }

    public static zzkb b() {
        return new zzkb("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public static zzkb c() {
        return new zzkb("Failed to parse the message.");
    }

    public static zzkb d() {
        return new zzkb("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
