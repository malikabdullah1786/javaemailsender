import { useState } from 'react'
import axios from 'axios'
import './App.css' // We might remove this if we use index.css exclusively, but Vite template has it. Let's stick to simple index.css for global styles.

function App() {
  const [to, setTo] = useState('')
  const [subject, setSubject] = useState('')
  const [body, setBody] = useState('')
  const [method, setMethod] = useState('SMTP')
  const [status, setStatus] = useState('')
  const [loading, setLoading] = useState(false)

  const sendEmail = async (e) => {
    e.preventDefault()
    setLoading(true)
    setStatus('')

    const emailData = { to, subject, body, method }

    try {
      const response = await axios.post('http://localhost:8080/api/send-email', emailData)
      if (response.status === 200) {
        setStatus('Email sent successfully!')
        // Optional: clear form
        // setTo('')
        // setSubject('')
        // setBody('')
      }
    } catch (error) {
      console.error("Error sending email:", error)
      setStatus(`Failed to send email. ${error.response ? error.response.data : error.message}`)
    } finally {
      setLoading(false)
    }
  }

  return (
    <div className="container">
      <div className="card">
        <h1>Email Ssender</h1>
        <form onSubmit={sendEmail}>
          <div className="form-group">
            <label htmlFor="to">To:</label>
            <input
              type="email"
              id="to"
              value={to}
              onChange={(e) => setTo(e.target.value)}
              required
              placeholder="recipient@example.com"
            />
          </div>

          <div className="form-group">
            <label htmlFor="subject">Subject:</label>
            <input
              type="text"
              id="subject"
              value={subject}
              onChange={(e) => setSubject(e.target.value)}
              required
              placeholder="Enter subject"
            />
          </div>

          <div className="form-group">
            <label htmlFor="method">Sending Method:</label>
            <select
              id="method"
              value={method}
              onChange={(e) => setMethod(e.target.value)}
            >
              <option value="SMTP">Hostinger SMTP</option>
              <option value="GMAIL_API">Gmail API</option>
            </select>
          </div>

          <div className="form-group">
            <label htmlFor="body">Message:</label>
            <textarea
              id="body"
              value={body}
              onChange={(e) => setBody(e.target.value)}
              required
              placeholder="Type your message here..."
              rows="5"
            ></textarea>
          </div>

          <button type="submit" disabled={loading}>
            {loading ? 'Sending...' : 'Send Email'}
          </button>
        </form>

        {status && <p className={`status ${status.includes('Failed') ? 'error' : 'success'}`}>{status}</p>}
      </div>
    </div>
  )
}

export default App
