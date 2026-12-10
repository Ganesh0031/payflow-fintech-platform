import { useState } from "react";
import type { FormEvent } from "react";

import {
  TextField,
  Button,
  Stack,
  Typography,
  Checkbox,
  FormControlLabel,
  Link,
  Alert,
} from "@mui/material";

import { Link as RouterLink } from "react-router-dom";
import AuthLayout, { PasswordField } from "./AuthLayout";

export default function LoginForm() {
  const [done, setDone] = useState(false);

  const handleSubmit = (e: FormEvent) => {
    e.preventDefault();
    setDone(true); // Call your login API here
  };

  return (
    <AuthLayout title="Welcome back" subtitle="Sign in to your PayFlow account.">
      <Stack component="form" spacing={2.5} onSubmit={handleSubmit}>
        {done && <Alert severity="info">Details are valid. Sign-in isn’t connected to a server yet.</Alert>}

        <TextField label="Email address" name="email" type="email" autoComplete="email" required fullWidth />
        <PasswordField label="Password" name="password" autoComplete="current-password" required fullWidth />

        <Stack direction="row" justifyContent="space-between" alignItems="center">
          <FormControlLabel
            control={<Checkbox name="remember" defaultChecked size="small" />}
            label={<Typography variant="body2">Remember me</Typography>}
          />
          <Link component={RouterLink} to="/forgot-password" underline="hover" variant="body2">
            Forgot password?
          </Link>
        </Stack>

        <Button type="submit" variant="contained" size="large" disableElevation fullWidth>
          Sign in
        </Button>

        <Typography sx={{ textAlign: "center", color: "text.secondary" }}>
          New to PayFlow?{" "}
          <Link component={RouterLink} to="/register" fontWeight={700} underline="hover">
            Create account
          </Link>
        </Typography>
      </Stack>
    </AuthLayout>
  );
}