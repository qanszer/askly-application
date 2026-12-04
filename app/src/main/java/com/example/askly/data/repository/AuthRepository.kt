package com.example.askly.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.UserProfileChangeRequest
import kotlinx.coroutines.tasks.await
import kotlin.coroutines.cancellation.CancellationException

class AuthRepository () {
    private val auth = FirebaseAuth.getInstance();

    fun registrationFunc (
        name: String,
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { result ->
                if (result.isSuccessful) {
                    val profile = UserProfileChangeRequest.Builder()
                        .setDisplayName(name)
                        .build()
                    result.result?.user?.updateProfile(profile)
                        ?.addOnCompleteListener { onResult(true, "Registration successful") } ?:
                            onResult(true, "Registration successful")
                } else {
                    onResult(false, result.exception?.message ?: "Registration failed")
                }
            }
    }

    fun loginFunc (
        email: String,
        password: String,
        onResult: (Boolean, String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { result ->
                if (result.isSuccessful) {
                    onResult(true, "Login successful")
                } else {
                    onResult(false, result.exception?.message ?: "Login failed")
                }
            }
    }

    fun logoutFunc() {
        auth.signOut()
    }

    fun getLoginUser() : String? {
        return auth.currentUser?.email
    }

    fun getLoginUsername() : String? {
        return auth.currentUser?.displayName
    }

    // used only for prof accounts
    fun isLogin() : Boolean {
        val user = auth.currentUser
        return user != null && !user.isAnonymous
    }

    fun currentUid() : String? {
        return auth.currentUser?.uid
    }

    suspend fun ensureSignedIn() : String? {
        auth.currentUser?.let { return it.uid }
        return try {
            auth.signInAnonymously().await().user?.uid
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            println("Anonymous sign-in failed: ${e.message}")
            null
        }
    }

    fun addUidListener(
        onChange: (String?) -> Unit
    ) : FirebaseAuth.AuthStateListener {
        val listener = FirebaseAuth.AuthStateListener { firebaseAuth ->
            onChange(firebaseAuth.currentUser?.uid)
        }
        auth.addAuthStateListener(listener)
        return listener
    }

    fun googleLoginFunc(
        idToken: String,
        onResult: (Boolean, String) -> Unit
    ) {
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener { result ->
                if (result.isSuccessful) {
                    onResult(true, "Login successful")
                } else {
                    onResult(false, result.exception?.message ?: "Google login failed")
                }
            }
    }


}