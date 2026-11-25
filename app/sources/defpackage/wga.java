package defpackage;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\bJ \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H§@¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lwga;", "", "Lwga$a;", "user", "Llbt;", "", "b", "(Lwga$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
public interface wga {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lwga$a;", "", "Lwga$a$a;", "a", "Lwga$a$a;", "getUser", "()Lwga$a$a;", "user", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final /* data */ class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("user")
        private final C0100a user;

        /* JADX INFO: renamed from: wga$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lwga$a$a;", "", "", "a", "Ljava/lang/String;", "getEmail", "()Ljava/lang/String;", "email", "b", "getPassword", "password", "infra-network-service-oauth"}, k = 1, mv = {2, 4, 0}, xi = 48)
        public static final /* data */ class C0100a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            @SerializedName("email")
            private final String email;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            @SerializedName("password")
            private final String password;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0100a)) {
                    return false;
                }
                C0100a c0100a = (C0100a) obj;
                return Intrinsics.f(this.email, c0100a.email) && Intrinsics.f(this.password, c0100a.password);
            }

            public final int hashCode() {
                return ((this.email == null ? 0 : this.email.hashCode()) * 31) + (this.password != null ? this.password.hashCode() : 0);
            }

            public final String toString() {
                return u.k("User(email=", this.email, ", password=", this.password, ")");
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.f(this.user, ((a) obj).user);
        }

        public final int hashCode() {
            if (this.user == null) {
                return 0;
            }
            return this.user.hashCode();
        }

        public final String toString() {
            return "Request(user=" + this.user + ")";
        }
    }

    @lro("/identity/auth/sign_in")
    Object b(@sf3 a aVar, Continuation<? super lbt<Unit>> continuation);
}
