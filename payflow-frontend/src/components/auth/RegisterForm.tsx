import { useState } from "react";
import type { FormEvent } from "react";

import {
  TextField,
  Button,
  Stack,
  Typography,
  Link,
  Alert,
  LinearProgress,
} from "@mui/material";

import { Link as RouterLink } from "react-router-dom";
import AuthLayout, { PasswordField } from "./AuthLayout";

export default function RegisterForm() {
  const [password, setPassword] = useState("");
  const [confirm, setConfirm] = useState("");
  const [error, setError] = useState("");
  const [done, setDone] = useState(false);

  const score = [
    password.length >= 8,
    /[a-z]/.test(password) && /[A-Z]/.test(password),
    /\d/.test(password),
    /[^A-Za-z0-9]/.test(password),
  ].filter(Boolean).length;

  const mismatch = confirm !== "" && password !== confirm;

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    setDone(false);
    if (password.length < 8) return setError("Password must contain at least 8 characters.");
    if (password !== confirm) return setError("Passwords do not match.");
    setError("");
    setDone(true); // Call your register API here
  };

  return (
    <AuthLayout title="Create your account" subtitle="It takes about a minute.">
      <Stack component="form" spacing={2} onSubmit={handleSubmit}>
        {error && <Alert severity="error">{error}</Alert>}
        {done && <Alert severity="success">Details are valid. Registration isn’t connected to a server yet.</Alert>}

        <TextField label="Full name" name="name" autoComplete="name" required fullWidth />
        <TextField label="Email address" name="email" type="email" autoComplete="email" required fullWidth />
        <TextField label="Phone number (optional)" name="phone" type="tel" autoComplete="tel" fullWidth />

        <PasswordField
          label="Password" value={password} autoComplete="new-password" required fullWidth
          onChange={(e) => setPassword(e.target.value)}
          helperText="Use 8 or more characters."
        />
        {password && (
          <LinearProgress
            variant="determinate"
            value={score * 25}
            color={score < 2 ? "error" : score < 4 ? "warning" : "success"}
            aria-label="Password strength"
            sx={{ borderRadius: 1, height: 6 }}
          />
        )}
        <PasswordField
          label="Confirm password" value={confirm} autoComplete="new-password" required fullWidth
          onChange={(e) => setConfirm(e.target.value)}
          error={mismatch}
          helperText={mismatch ? "Passwords do not match." : ""}
        />

        <Button type="submit" variant="contained" size="large" disableElevation fullWidth>
          Create account
        </Button>

        <Typography sx={{ textAlign: "center", color: "text.secondary" }}>
          Already have an account?{" "}
          <Link component={RouterLink} to="/login" fontWeight={700} underline="hover">
            Sign in
          </Link>
        </Typography>
      </Stack>
    </AuthLayout>
  );
}