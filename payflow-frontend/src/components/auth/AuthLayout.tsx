import { useState } from "react";
import type { ReactNode } from "react";

import {
  Box,
  Stack,
  Typography,
  TextField,
  IconButton,
  InputAdornment,
  ThemeProvider,
  createTheme,
} from "@mui/material";

import type { TextFieldProps } from "@mui/material";

import {
  Visibility,
  VisibilityOff,
  CheckCircle,
} from "@mui/icons-material";

const font = '"Manrope", system-ui, sans-serif';
const theme = createTheme({
  palette: {
    primary: { main: "#2457E6", dark: "#1B43B8" },
    text: { primary: "#0C1B3D", secondary: "#5B6785" },
  },
  typography: { fontFamily: font, button: { textTransform: "none", fontWeight: 700 } },
  shape: { borderRadius: 10 },
  components: {
    MuiOutlinedInput: { styleOverrides: { root: { backgroundColor: "#F6F8FD" } } },
    MuiButton: { styleOverrides: { sizeLarge: { padding: "13px", fontSize: 16 } } },
  },
});

const steps = [
  ["Payment sent", "From Aarav, 10:42 AM"],
  ["Verified", "Details checked"],
  ["Money received", "To Priya, 10:42 AM"],
];

export function PasswordField(props: TextFieldProps) {
  const [show, setShow] = useState(false);
  return (
    <TextField
      {...props}
      type={show ? "text" : "password"}
      InputProps={{
        endAdornment: (
          <InputAdornment position="end">
            <IconButton
              edge="end"
              aria-label={show ? "Hide password" : "Show password"}
              onClick={() => setShow(!show)}
            >
              {show ? <VisibilityOff /> : <Visibility />}
            </IconButton>
          </InputAdornment>
        ),
      }}
    />
  );
}

type Props = { title: string; subtitle: string; children: ReactNode };

export default function AuthLayout({ title, subtitle, children }: Props) {
  return (
    <ThemeProvider theme={theme}>
      <style>{`@import url('https://fonts.googleapis.com/css2?family=Manrope:wght@400;600;700;800&display=swap');`}</style>
      <Box sx={{
        minHeight: "100vh", display: "grid", bgcolor: "#fff", color: "text.primary",
        fontFamily: font, gridTemplateColumns: { xs: "1fr", md: "1fr 1fr" },
      }}>
        {/* Brand panel, hidden on phones */}
        <Box sx={{
          display: { xs: "none", md: "flex" }, flexDirection: "column",
          justifyContent: "space-between", gap: 4, p: 6, color: "#fff", bgcolor: "#0C1B3D",
        }}>
          <Typography variant="h5" fontWeight={800}>PayFlow</Typography>

          <Box sx={{ maxWidth: 440 }}>
            <Typography variant="h3" component="p" fontWeight={800} sx={{ lineHeight: 1.15, mb: 5 }}>
              Send money and see where it is.
            </Typography>

            <Box sx={{ bgcolor: "#fff", color: "#0C1B3D", borderRadius: 4, p: 3.5 }}>
              <Typography variant="body2" color="text.secondary">Sample transfer</Typography>
              <Typography variant="h4" fontWeight={800} sx={{ mb: 3 }}>₹2,500.00</Typography>
              {steps.map(([name, detail], i) => (
                <Box key={name} sx={{
                  display: "flex", gap: 2, position: "relative", pb: i < 2 ? 2.5 : 0,
                  "&::before": i < 2 ? {
                    content: '""', position: "absolute", left: 11, top: 22,
                    bottom: 2, width: 2, bgcolor: "#12A875",
                  } : {},
                }}>
                  <CheckCircle sx={{ color: "#12A875" }} />
                  <Box>
                    <Typography fontWeight={700}>{name}</Typography>
                    <Typography variant="body2" color="text.secondary">{detail}</Typography>
                  </Box>
                </Box>
              ))}
            </Box>
          </Box>

          <Typography variant="body2" sx={{ opacity: 0.7 }}>
            A portfolio project. No real money moves.
          </Typography>
        </Box>

        {/* Form side */}
        <Stack alignItems="center" justifyContent="center" sx={{ px: 3, py: 6 }}>
          <Box sx={{ width: "100%", maxWidth: 400 }}>
            <Typography variant="h6" fontWeight={800} color="primary"
              sx={{ display: { md: "none" }, mb: 4 }}>
              PayFlow
            </Typography>
            <Typography variant="h4" component="h1" fontWeight={800}>{title}</Typography>
            <Typography color="text.secondary" sx={{ mt: 1, mb: 4 }}>{subtitle}</Typography>
            {children}
          </Box>
        </Stack>
      </Box>
    </ThemeProvider>
  );
}