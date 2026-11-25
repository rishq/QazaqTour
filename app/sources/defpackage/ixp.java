package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ixp {
    private final String email;
    private final String expires;
    private final String facebook_id;
    private final boolean facebook_offline_access;
    private final boolean facebook_publish_checkins;
    private final boolean facebook_publish_stream;
    private final String first_name;
    private final String last_name;
    private final String token;
    private final boolean twitter_update;

    public ixp(String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2, boolean z3, boolean z4) {
        this.token = str;
        this.expires = str2;
        this.first_name = str3;
        this.last_name = str4;
        this.email = str5;
        this.facebook_id = str6;
        this.twitter_update = z;
        this.facebook_publish_checkins = z2;
        this.facebook_publish_stream = z3;
        this.facebook_offline_access = z4;
    }

    public String getEmail() {
        return this.email;
    }

    public String getExpires() {
        return this.expires;
    }

    public String getFacebook_id() {
        return this.facebook_id;
    }

    public String getFirst_name() {
        return this.first_name;
    }

    public String getLast_name() {
        return this.last_name;
    }

    public String getToken() {
        return this.token;
    }

    public boolean isFacebook_offline_access() {
        return this.facebook_offline_access;
    }

    public boolean isFacebook_publish_checkins() {
        return this.facebook_publish_checkins;
    }

    public boolean isFacebook_publish_stream() {
        return this.facebook_publish_stream;
    }

    public boolean isTwitter_update() {
        return this.twitter_update;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Permissions [token=");
        sb.append(this.token);
        sb.append(", expires=");
        sb.append(this.expires);
        sb.append(", first_name=");
        sb.append(this.first_name);
        sb.append(", last_name=");
        sb.append(this.last_name);
        sb.append(", email=");
        sb.append(this.email);
        sb.append(", facebook_id=");
        sb.append(this.facebook_id);
        sb.append(", twitter_update=");
        sb.append(this.twitter_update);
        sb.append(", facebook_publish_checkins=");
        sb.append(this.facebook_publish_checkins);
        sb.append(", facebook_publish_stream=");
        sb.append(this.facebook_publish_stream);
        sb.append(", facebook_offline_access=");
        return u.m("]", sb, this.facebook_offline_access);
    }
}
