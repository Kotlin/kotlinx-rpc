/*
 * Copyright 2023-2026 JetBrains s.r.o and contributors. Use of this source code is governed by the Apache 2.0 license.
 */

package kotlinx.rpc.sample.spring.security.jpa

import jakarta.persistence.CollectionTable
import jakarta.persistence.Column
import jakarta.persistence.ElementCollection
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.Table

@Entity
@Table(name = "user_account")
class UserAccount(
    @Id
    val username: String,
    @Column(name = "password_hash")
    val passwordHash: String,
    @ElementCollection
    @CollectionTable(name = "user_account_role", joinColumns = [JoinColumn(name = "username")])
    @Column(name = "role_name")
    val roles: Set<String>,
)