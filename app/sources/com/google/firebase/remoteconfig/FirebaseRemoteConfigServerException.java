package com.google.firebase.remoteconfig;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {
    public final int b;

    public FirebaseRemoteConfigServerException(String str) {
        super(str);
        this.b = -1;
    }

    public FirebaseRemoteConfigServerException(int i, String str, FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) {
        super(str, firebaseRemoteConfigServerException);
        this.b = i;
    }

    public FirebaseRemoteConfigServerException(int i, int i2, String str) {
        super(str);
        this.b = i;
    }

    public FirebaseRemoteConfigServerException(int i, String str) {
        super(str);
        this.b = i;
    }
}
